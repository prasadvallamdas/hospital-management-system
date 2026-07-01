function AuthLayout({ eyebrow, title, subtitle, contentKey, role, children }) {
  return (
    <main className={`auth-page role-${role}`}>
      <section className="auth-intro" aria-label="Hospital management system">
        <div className="brand-lockup">
          <img src="/CareFlow-Logo.png" alt="CareFlow" />
        </div>
        <div className="intro-copy">
          <div className="intro-copy-animated" key={contentKey}>
            <p>{eyebrow}</p>
            <h1>{title}</h1>
            <span>{subtitle}</span>
          </div>
        </div>
      </section>

      <section className="auth-panel" aria-label={title}>
        {children}
      </section>
    </main>
  );
}

export default AuthLayout;
