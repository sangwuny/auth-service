package org.sangwuny.backend;

import org.apache.catalina.Context;
import org.apache.catalina.startup.Tomcat;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;
import org.sangwuny.backend.config.WebConfig;

import java.io.File;

public class App {

    /**
     * 운영 환경(ECS 등)에서 포트는 보통 환경변수로 주입됩니다.
     * 예: PORT=8080
     */
    private static final String PORT_ENV = "PORT";

    /**
     * PORT 환경변수가 없거나 잘못된 값이면 이 기본 포트를 사용합니다.
     */
    private static final int DEFAULT_PORT = 8080;

    /**
     * Tomcat Context Path(애플리케이션 루트 경로).
     * ""  => http://localhost:8080/health 처럼 루트부터 시작
     * "/api" => http://localhost:8080/api/health 처럼 /api 아래로 들어감
     */
    private static final String CONTEXT_PATH = "";

    public static void main(String[] args) throws Exception {
        // 1) 실행 포트 결정 (환경변수 PORT 우선, 없으면 8080)
        int port = resolvePort();
        System.out.println(">>> Starting embedded Tomcat on port " + port);

        // 2) 임베디드 Tomcat 생성 및 포트 설정
        Tomcat tomcat = createTomcat(port);

        // 3) Tomcat Context 생성 (웹앱 루트 디렉토리 필요)
        Context context = createContext(tomcat);

        // 4) Spring WebApplicationContext 생성 (Spring 설정 로딩)
        //    ※ 여기서는 refresh()를 직접 호출하지 않습니다.
        //      DispatcherServlet이 초기화되는 과정에서 올바른 순서로 초기화됩니다.
        AnnotationConfigWebApplicationContext appCtx = createAppContext();

        // 5) Spring 컨텍스트가 Servlet 기반 환경임을 알 수 있도록 ServletContext 연결
        //    @EnableWebMvc 등이 동작할 때 ServletContext가 필요할 수 있습니다.
        appCtx.setServletContext(context.getServletContext());

        // 6) DispatcherServlet 등록 (Spring MVC의 진입점)
        //    모든 HTTP 요청이 DispatcherServlet으로 들어오고,
        //    @RestController, @RequestMapping 등의 핸들러로 라우팅됩니다.
        registerDispatcherServlet(context, appCtx);

        // 7) "종료 시 정리(clean-up)"를 위한 Shutdown Hook 등록
        //    - 로컬에서 Ctrl + C로 종료할 때
        //    - ECS에서 배포/스케일링으로 SIGTERM(종료 신호)이 올 때
        //    아래 코드가 실행되어 리소스를 깔끔하게 정리합니다.
        registerShutdownHook(tomcat, appCtx);

        // 8) Tomcat 시작 (여기서 실제로 포트 리스닝이 시작됨)
        tomcat.start();
        System.out.println(">>> Tomcat started. Try: http://localhost:" + port + "/health");

        // 9) JVM이 바로 종료되지 않도록 현재 스레드를 대기 상태로 유지
        //    이 코드가 없으면 메인 스레드가 끝나면서 서버가 바로 꺼질 수 있습니다.
        tomcat.getServer().await();
    }

    /**
     * 환경변수 PORT를 읽어 서버 포트를 결정합니다.
     * - 값이 없으면 DEFAULT_PORT 사용
     * - 숫자가 아니면 DEFAULT_PORT 사용
     * - 유효 범위(1~65535)가 아니면 DEFAULT_PORT 사용
     */
    private static int resolvePort() {
        String portValue = System.getenv().getOrDefault(PORT_ENV, String.valueOf(DEFAULT_PORT));

        try {
            int parsed = Integer.parseInt(portValue);

            // TCP 포트는 1~65535 범위여야 정상입니다.
            if (parsed >= 1 && parsed <= 65535) {
                return parsed;
            }

            // 범위를 벗어나면 기본 포트로 fallback
            System.out.println(">>> Invalid PORT range: " + parsed + ", fallback to " + DEFAULT_PORT);
            return DEFAULT_PORT;
        } catch (NumberFormatException e) {
            // 숫자가 아니면 기본 포트로 fallback
            System.out.println(">>> PORT is not a number: " + portValue + ", fallback to " + DEFAULT_PORT);
            return DEFAULT_PORT;
        }
    }

    /**
     * 임베디드 Tomcat 인스턴스를 생성합니다.
     * 중요한 포인트:
     * - tomcat.setPort(port)만으로는 실제 커넥터가 생성되지 않아 "리스닝이 안 되는" 경우가 있을 수 있습니다.
     * - 그래서 tomcat.getConnector()를 호출하여 기본 HTTP 커넥터를 "명시적으로 생성"합니다.
     */
    private static Tomcat createTomcat(int port) {
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(port);

        // ★ 중요: 기본 HTTP 커넥터 생성 (Tomcat이 실제로 포트를 열고 LISTEN 하게 됨)
        tomcat.getConnector();

        return tomcat;
    }

    /**
     * Tomcat Context(웹 애플리케이션 단위)를 생성합니다.
     *
     * Tomcat은 웹앱을 실행하기 위해 "docBase(문서 루트 경로)"가 필요합니다.
     * 여기서는 OS 임시 디렉토리를 사용합니다.
     * - 로컬 개발/컨테이너 환경 모두에서 무난합니다.
     */
    private static Context createContext(Tomcat tomcat) {
        File baseDir = new File(System.getProperty("java.io.tmpdir"));

        // CONTEXT_PATH가 ""이면 루트 경로로 동작합니다.
        // 예: http://localhost:8080/health
        return tomcat.addContext(CONTEXT_PATH, baseDir.getAbsolutePath());
    }

    /**
     * Spring의 Java Config 기반 WebApplicationContext를 생성합니다.
     * WebConfig.class 안에:
     * - @Configuration
     * - @EnableWebMvc
     * - @ComponentScan
     * 같은 설정이 들어있고, 여기서 컨트롤러(@RestController)도 스캔됩니다.
     */
    private static AnnotationConfigWebApplicationContext createAppContext() {
        AnnotationConfigWebApplicationContext appCtx = new AnnotationConfigWebApplicationContext();
        appCtx.register(WebConfig.class);
        return appCtx;
    }

    /**
     * DispatcherServlet을 Tomcat에 등록합니다.
     *
     * DispatcherServlet이 하는 일(아주 중요):
     * - 들어오는 HTTP 요청을 받아서
     * - @RestController / @RequestMapping 메서드로 라우팅하고
     * - 응답(JSON 등)을 만들어 반환합니다.
     */
    private static void registerDispatcherServlet(Context context, AnnotationConfigWebApplicationContext appCtx) {
        DispatcherServlet dispatcherServlet = new DispatcherServlet(appCtx);

        // Servlet 이름: "dispatcher"
        // setLoadOnStartup(1): 서버 시작 시점에 미리 초기화
        Tomcat.addServlet(context, "dispatcher", dispatcherServlet).setLoadOnStartup(1);

        // "/"로 들어오는 모든 요청을 dispatcher로 매핑
        // 예: GET /health  -> dispatcher -> HealthController로 라우팅
        context.addServletMappingDecoded("/", "dispatcher");
    }

    /**
     * 서버 종료 시(예: Ctrl+C, ECS Task 종료 등) 자원을 깔끔하게 정리하기 위한 훅을 등록합니다.
     *
     * 정리 순서(권장):
     * 1) Spring 컨텍스트 닫기 (Bean 정리, 리소스 해제)
     * 2) Tomcat stop (커넥터/스레드/리소스 정리)
     */
    private static void registerShutdownHook(Tomcat tomcat, AnnotationConfigWebApplicationContext appCtx) {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println(">>> Shutdown hook triggered. Stopping server...");

            // 1) Spring 컨텍스트 종료
            try {
                appCtx.close();
                System.out.println(">>> Spring context closed.");
            } catch (Exception e) {
                System.out.println(">>> Failed to close Spring context: " + e.getMessage());
            }

            // 2) Tomcat 종료
            try {
                tomcat.stop();
                System.out.println(">>> Tomcat stopped.");
            } catch (Exception e) {
                System.out.println(">>> Failed to stop Tomcat: " + e.getMessage());
            }
        }, "shutdown-hook"));
    }
}
