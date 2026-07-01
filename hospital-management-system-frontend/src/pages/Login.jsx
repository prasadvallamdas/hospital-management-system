import { useMemo, useState } from 'react';
import toast from 'react-hot-toast';
import { Link, useNavigate, useSearchParams } from 'react-router-dom';
import apiClient, { extractErrorMessage } from '../api/apiClient.js';
import { saveSession } from '../auth/authStorage.js';
import { normalizeRole, ROLE_CONFIG, ROLE_KEYS, ROLE_THEME } from '../auth/roleConfig.js';
import AuthLayout from '../components/AuthLayout.jsx';
import RoleSwitcher from '../components/RoleSwitcher.jsx';

function findToken(payload) {
  if (!payload) {
    return '';
  }

  if (typeof payload === 'string') {
    return payload;
  }

  const candidates = [
    payload.token,
    payload.jwt,
    payload.jwtToken,
    payload.accessToken,
    payload.data,
    payload.data?.token,
    payload.data?.jwt,
    payload.data?.jwtToken,
    payload.data?.accessToken,
  ];

  return candidates.find((candidate) => typeof candidate === 'string' && candidate.trim()) ?? '';
}

function isValidEmail(email) {
  return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email);
}

function toastForRole(role) {
  const theme = ROLE_THEME[role];

  return {
    style: {
      background: theme.accent,
      color: theme.text,
    },
    iconTheme: {
      primary: theme.text,
      secondary: theme.accent,
    },
  };
}

function Login() {
  const navigate = useNavigate();
  const [searchParams, setSearchParams] = useSearchParams();
  const activeRole = normalizeRole(searchParams.get('role'));
  const roleConfig = ROLE_CONFIG[activeRole];
  const [formData, setFormData] = useState({
    email: '',
    password: '',
  });
  const [fieldErrors, setFieldErrors] = useState({});
  const [isSubmitting, setIsSubmitting] = useState(false);

  const isFormReady = useMemo(
    () => formData.email.trim() && formData.password.trim(),
    [formData],
  );

  function handleRoleChange(role) {
    setSearchParams({ role });
    setFormData({ email: '', password: '' });
    setFieldErrors({});
  }

  function handleChange(event) {
    const { name, value } = event.target;

    setFormData((current) => ({
      ...current,
      [name]: value,
    }));
    setFieldErrors((current) => ({
      ...current,
      [name]: '',
    }));
  }

  function validateForm() {
    const nextErrors = {};

    if (!isValidEmail(formData.email.trim())) {
      nextErrors.email = 'Enter a valid email address.';
    }

    if (!formData.password.trim()) {
      nextErrors.password = 'Password is required.';
    }

    setFieldErrors(nextErrors);
    return Object.keys(nextErrors).length === 0;
  }

  async function handleSubmit(event) {
    event.preventDefault();

    if (!validateForm()) {
      toast.error('Please fix the highlighted fields.', toastForRole(activeRole));
      return;
    }

    setIsSubmitting(true);

    try {
      const response = await apiClient.post('/auth/login', {
        email: formData.email.trim(),
        password: formData.password,
      });
      const token = findToken(response.data);

      if (!token) {
        toast.error('Login worked, but no JWT token was found in the response body.', toastForRole(activeRole));
        return;
      }

      saveSession({ token, email: formData.email.trim(), role: activeRole });
      toast.success(`${roleConfig.label} login successful.`, toastForRole(activeRole));
      navigate(`/dashboard/${activeRole}`, { replace: true });
    } catch (error) {
      toast.error(extractErrorMessage(error), toastForRole(activeRole));
    } finally {
      setIsSubmitting(false);
    }
  }

  return (
    <AuthLayout
      contentKey={`login-${activeRole}`}
      eyebrow={roleConfig.loginEyebrow}
      role={activeRole}
      subtitle={roleConfig.loginSubtitle}
      title={roleConfig.loginTitle}
    >
      <form
        className={`form-stack animated-form role-form role-${activeRole}`}
        key={`login-card-${activeRole}`}
        onSubmit={handleSubmit}
      >
        <RoleSwitcher activeRole={activeRole} onRoleChange={handleRoleChange} />

        <div className="form-header" key={`login-form-${activeRole}`}>
          <h2>{activeRole === ROLE_KEYS.owner ? 'Owner login' : `${roleConfig.label} login`}</h2>
          <p>Enter your registered email and password.</p>
        </div>

        <label>
          Email
          <input
            aria-invalid={Boolean(fieldErrors.email)}
            autoComplete="email"
            name="email"
            onChange={handleChange}
            placeholder="Enter email"
            type="email"
            value={formData.email}
          />
          {fieldErrors.email ? <span className="field-error">{fieldErrors.email}</span> : null}
        </label>

        <label>
          Password
          <input
            aria-invalid={Boolean(fieldErrors.password)}
            autoComplete="current-password"
            name="password"
            onChange={handleChange}
            placeholder="Enter password"
            type="password"
            value={formData.password}
          />
          {fieldErrors.password ? <span className="field-error">{fieldErrors.password}</span> : null}
        </label>

        <div className="form-meta-row">
          <span />
          <Link to={`/forgot-password?role=${activeRole}`}>Forgot Password?</Link>
        </div>

        <button className="primary-button" disabled={!isFormReady || isSubmitting} type="submit">
          {isSubmitting ? 'Signing in...' : 'Sign in'}
        </button>

        <p className="switch-link">
          Don&apos;t have an Account?{' '}
          <Link to={`/register?role=${activeRole}`}>Signup</Link>
        </p>
      </form>
    </AuthLayout>
  );
}

export default Login;
