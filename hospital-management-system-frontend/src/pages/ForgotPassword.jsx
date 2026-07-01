import { Link, useSearchParams } from 'react-router-dom';
import { normalizeRole, ROLE_CONFIG } from '../auth/roleConfig.js';
import AuthLayout from '../components/AuthLayout.jsx';

function ForgotPassword() {
  const [searchParams] = useSearchParams();
  const activeRole = normalizeRole(searchParams.get('role'));
  const roleConfig = ROLE_CONFIG[activeRole];

  return (
    <AuthLayout
      contentKey={`forgot-${activeRole}`}
      eyebrow={`${roleConfig.label} recovery`}
      role={activeRole}
      subtitle="Password reset can be connected after the backend exposes a recovery endpoint."
      title={`Recover your ${roleConfig.label.toLowerCase()} account`}
    >
      <section className="form-stack animated-form">
        <div className="form-header">
          <h2>Forgot Password?</h2>
          <p>
            For now, ask the system administrator to reset this account. We can wire email OTP or
            reset-link recovery when your backend endpoint is ready.
          </p>
        </div>

        <Link className="primary-button link-button" to={`/login?role=${activeRole}`}>
          Back to sign in
        </Link>
      </section>
    </AuthLayout>
  );
}

export default ForgotPassword;
