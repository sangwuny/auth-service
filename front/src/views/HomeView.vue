<template>
  <main class="auth-page">
    <div class="auth-backdrop" aria-hidden="true">
      <span class="orb orb-one"></span>
      <span class="orb orb-two"></span>
      <span class="orb orb-three"></span>
      <span class="grid-sheen"></span>
    </div>

    <header class="auth-header">
      <div class="brand">
        <div class="brand-mark">AS</div>
        <div>
          <p class="brand-title">AUTH SERVICE</p>
          <p class="brand-sub">Secure onboarding studio</p>
        </div>
      </div>
      <div class="status-pill">Beta preview</div>
    </header>

    <section class="auth-hero">
      <div class="hero-copy">
        <p class="eyebrow">서비스 온보딩</p>
        <h1>회원가입과 로그인을 빠르게 연결하세요.</h1>
        <p class="hero-lead">
          브랜드 경험을 해치지 않는 인증 플로우를 준비했습니다. 지금은 프론트만 연결되어 있고,
          추후 API를 연동할 수 있도록 구조를 분리해두었습니다.
        </p>
        <div class="hero-highlights">
          <div>
            <p class="highlight-title">실시간 폼 검증</p>
            <p class="highlight-desc">필드 구성이 유연해 백엔드 스키마에 맞춰 확장 가능합니다.</p>
          </div>
          <div>
            <p class="highlight-title">모바일 우선 레이아웃</p>
            <p class="highlight-desc">작은 화면에서도 두 플로우가 자연스럽게 전환됩니다.</p>
          </div>
          <div>
            <p class="highlight-title">바로 교체 가능</p>
            <p class="highlight-desc">버튼 이벤트만 연결하면 실제 인증과 연동됩니다.</p>
          </div>
        </div>
      </div>
    </section>

    <section class="auth-grid">
      <form class="form-card" @submit.prevent>
        <div class="form-header">
          <p class="eyebrow">로그인</p>
          <h2>다시 만나서 반가워요.</h2>
          <p class="form-sub">등록된 계정으로 안전하게 접속하세요.</p>
        </div>
        <label class="field">
          <span>이메일</span>
          <input type="email" name="email" placeholder="you@example.com" autocomplete="email" required />
        </label>
        <label class="field">
          <span>비밀번호</span>
          <input type="password" name="password" placeholder="••••••••" autocomplete="current-password" required />
        </label>
        <div class="form-row">
          <label class="checkbox">
            <input type="checkbox" name="remember" />
            <span>자동 로그인</span>
          </label>
          <a class="link" href="#">비밀번호 찾기</a>
        </div>
        <button class="primary" type="submit">로그인</button>
        <p class="hint">로그인 API 연동 후 오류 메시지를 이곳에 노출할 수 있어요.</p>
      </form>

      <form class="form-card accent" @submit.prevent>
        <div class="form-header">
          <p class="eyebrow">회원가입</p>
          <h2>새 계정을 시작하세요.</h2>
          <p class="form-sub">기본 정보를 입력하면 바로 가입 흐름을 테스트할 수 있습니다.</p>
        </div>
        <label class="field">
          <span>이름</span>
          <input type="text" name="name" placeholder="홍길동" autocomplete="name" required />
        </label>
        <label class="field">
          <span>이메일</span>
          <input type="email" name="signup-email" placeholder="hello@brand.com" autocomplete="email" required />
        </label>
        <label class="field">
          <span>비밀번호</span>
          <input type="password" name="signup-password" placeholder="8자 이상" autocomplete="new-password" required />
        </label>
        <label class="checkbox">
          <input type="checkbox" name="terms" />
          <span>서비스 이용약관과 개인정보 처리방침에 동의합니다.</span>
        </label>
        <button class="primary" type="submit">회원가입</button>
        <p class="hint">가입 완료 후 이메일 인증 동선을 추가할 수 있습니다.</p>
      </form>
    </section>
  </main>
</template>

<style scoped>
.auth-page {
  --ink: #0f1f1c;
  --ink-soft: rgba(15, 31, 28, 0.7);
  --accent: #ff7a59;
  --accent-deep: #de4f2a;
  --surface: rgba(255, 255, 255, 0.92);
  --surface-strong: #ffffff;
  --stroke: rgba(15, 31, 28, 0.12);
  --shadow: 0 30px 80px rgba(22, 42, 38, 0.12);
  position: relative;
  min-height: 100vh;
  padding: clamp(2rem, 6vw, 4rem);
  color: var(--ink);
  background: radial-gradient(circle at top left, #fff1e8 0%, transparent 55%),
    linear-gradient(135deg, #e2f6f1 0%, #f7fbff 40%, #fff5ea 100%);
  overflow: hidden;
}

.auth-backdrop {
  position: absolute;
  inset: 0;
  pointer-events: none;
}

.orb {
  position: absolute;
  border-radius: 50%;
  filter: blur(0.5px);
  opacity: 0.9;
  animation: float 12s ease-in-out infinite;
}

.orb-one {
  width: 280px;
  height: 280px;
  background: radial-gradient(circle, rgba(255, 122, 89, 0.4), rgba(255, 122, 89, 0));
  top: -80px;
  right: 10%;
}

.orb-two {
  width: 220px;
  height: 220px;
  background: radial-gradient(circle, rgba(84, 201, 179, 0.35), rgba(84, 201, 179, 0));
  bottom: 10%;
  left: -60px;
  animation-delay: -4s;
}

.orb-three {
  width: 160px;
  height: 160px;
  background: radial-gradient(circle, rgba(90, 140, 255, 0.3), rgba(90, 140, 255, 0));
  top: 40%;
  right: -40px;
  animation-delay: -7s;
}

.grid-sheen {
  position: absolute;
  inset: 0;
  background-image: linear-gradient(rgba(15, 31, 28, 0.05) 1px, transparent 1px),
    linear-gradient(90deg, rgba(15, 31, 28, 0.05) 1px, transparent 1px);
  background-size: 120px 120px;
  mix-blend-mode: multiply;
  opacity: 0.3;
}

.auth-header {
  position: relative;
  z-index: 2;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 1rem;
  margin-bottom: clamp(2rem, 6vw, 3rem);
}

.brand {
  display: flex;
  align-items: center;
  gap: 1rem;
}

.brand-mark {
  font-family: 'Space Grotesk', sans-serif;
  font-weight: 700;
  font-size: 1.2rem;
  letter-spacing: 0.12em;
  background: var(--ink);
  color: #fff;
  padding: 0.7rem 0.9rem;
  border-radius: 14px;
}

.brand-title {
  font-family: 'Space Grotesk', sans-serif;
  letter-spacing: 0.22em;
  font-size: 0.75rem;
  margin-bottom: 0.2rem;
}

.brand-sub {
  font-size: 0.9rem;
  color: var(--ink-soft);
}

.status-pill {
  font-size: 0.75rem;
  letter-spacing: 0.16em;
  text-transform: uppercase;
  padding: 0.5rem 0.9rem;
  border-radius: 999px;
  border: 1px solid rgba(255, 122, 89, 0.4);
  color: var(--accent-deep);
  background: rgba(255, 255, 255, 0.7);
}

.auth-hero {
  position: relative;
  z-index: 2;
  max-width: 720px;
  margin-bottom: clamp(2.5rem, 6vw, 4rem);
  animation: rise 0.8s ease forwards;
}

.hero-copy h1 {
  font-family: 'Space Grotesk', sans-serif;
  font-size: clamp(2.2rem, 4vw, 3.2rem);
  line-height: 1.1;
  margin-bottom: 1rem;
}

.eyebrow {
  text-transform: uppercase;
  letter-spacing: 0.25em;
  font-size: 0.72rem;
  color: var(--accent-deep);
  font-weight: 600;
  margin-bottom: 0.5rem;
}

.hero-lead {
  font-size: 1.05rem;
  color: var(--ink-soft);
  margin-bottom: 2rem;
}

.hero-highlights {
  display: grid;
  gap: 1.2rem;
}

.highlight-title {
  font-weight: 600;
  margin-bottom: 0.35rem;
}

.highlight-desc {
  color: var(--ink-soft);
  font-size: 0.95rem;
}

.auth-grid {
  position: relative;
  z-index: 2;
  display: grid;
  gap: clamp(1.5rem, 3vw, 2.5rem);
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  animation: rise 0.9s ease forwards;
  animation-delay: 0.1s;
}

.form-card {
  background: var(--surface);
  border: 1px solid var(--stroke);
  border-radius: 24px;
  padding: clamp(1.5rem, 4vw, 2.4rem);
  box-shadow: var(--shadow);
  display: grid;
  gap: 1.2rem;
  backdrop-filter: blur(18px);
}

.form-card.accent {
  border-color: rgba(255, 122, 89, 0.35);
  box-shadow: 0 35px 80px rgba(255, 122, 89, 0.12);
}

.form-header h2 {
  font-family: 'Space Grotesk', sans-serif;
  font-size: 1.6rem;
  margin-bottom: 0.4rem;
}

.form-sub {
  color: var(--ink-soft);
  font-size: 0.95rem;
}

.field {
  display: grid;
  gap: 0.6rem;
  font-size: 0.9rem;
}

.field span {
  color: var(--ink-soft);
}

.field input {
  border: 1px solid transparent;
  background: var(--surface-strong);
  border-radius: 14px;
  padding: 0.85rem 1rem;
  font-size: 0.95rem;
  transition: border 0.2s ease, box-shadow 0.2s ease;
}

.field input:focus {
  outline: none;
  border-color: rgba(255, 122, 89, 0.6);
  box-shadow: 0 0 0 4px rgba(255, 122, 89, 0.15);
}

.form-row {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 1rem;
  font-size: 0.85rem;
}

.checkbox {
  display: inline-flex;
  align-items: center;
  gap: 0.5rem;
  font-size: 0.85rem;
  color: var(--ink-soft);
}

.checkbox input {
  width: 16px;
  height: 16px;
  accent-color: var(--accent);
}

.link {
  color: var(--accent-deep);
  font-weight: 600;
}

.primary {
  border: none;
  border-radius: 999px;
  padding: 0.9rem 1.6rem;
  font-weight: 600;
  font-size: 1rem;
  cursor: pointer;
  color: #fff;
  background: linear-gradient(135deg, var(--accent), var(--accent-deep));
  box-shadow: 0 18px 35px rgba(255, 122, 89, 0.35);
  transition: transform 0.2s ease, box-shadow 0.2s ease;
}

.primary:hover {
  transform: translateY(-2px);
  box-shadow: 0 22px 45px rgba(255, 122, 89, 0.4);
}

.hint {
  font-size: 0.85rem;
  color: var(--ink-soft);
}

@keyframes float {
  0%,
  100% {
    transform: translateY(0px);
  }
  50% {
    transform: translateY(18px);
  }
}

@keyframes rise {
  from {
    opacity: 0;
    transform: translateY(16px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

@media (min-width: 960px) {
  .auth-page {
    padding: clamp(3rem, 6vw, 5rem);
  }

  .auth-hero {
    margin-bottom: clamp(3rem, 5vw, 5rem);
  }

  .auth-grid {
    grid-template-columns: repeat(2, minmax(320px, 1fr));
  }
}

@media (max-width: 720px) {
  .auth-header {
    flex-direction: column;
    align-items: flex-start;
  }

  .form-row {
    flex-direction: column;
    align-items: flex-start;
  }
}

@media (prefers-reduced-motion: reduce) {
  .orb,
  .auth-hero,
  .auth-grid {
    animation: none;
  }
}
</style>
