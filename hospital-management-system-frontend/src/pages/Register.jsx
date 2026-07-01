import { useMemo, useState } from 'react';
import toast from 'react-hot-toast';
import { Link, useNavigate, useSearchParams } from 'react-router-dom';
import apiClient, { extractErrorMessage } from '../api/apiClient.js';
import { normalizeRole, ROLE_CONFIG, ROLE_THEME } from '../auth/roleConfig.js';
import AuthLayout from '../components/AuthLayout.jsx';
import RoleSwitcher from '../components/RoleSwitcher.jsx';

function createInitialFormData(fields) {
  return fields.reduce((formData, field) => {
    formData[field.name] = '';
    return formData;
  }, {});
}

function isValidEmail(email) {
  return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email);
}

function isValidPhone(phone) {
  return /^[6-9]\d{9}$/.test(phone);
}

function cleanPayload(formData) {
  return Object.entries(formData).reduce((payload, [key, value]) => {
    const trimmedValue = String(value).trim();

    if (trimmedValue) {
      payload[key] = key.toLowerCase().includes('age') || key.toLowerCase().includes('worth')
        ? Number(trimmedValue)
        : trimmedValue;
    }

    return payload;
  }, {});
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

function Register() {
  const navigate = useNavigate();
  const [searchParams, setSearchParams] = useSearchParams();
  const activeRole = normalizeRole(searchParams.get('role'));
  const roleConfig = ROLE_CONFIG[activeRole];
  const [formData, setFormData] = useState(() => createInitialFormData(roleConfig.registerFields));
  const [fieldErrors, setFieldErrors] = useState({});
  const [isSubmitting, setIsSubmitting] = useState(false);

  const isFormReady = useMemo(
    () =>
      formData[roleConfig.nameKey]?.trim() &&
      formData[roleConfig.phoneKey]?.trim() &&
      formData[roleConfig.emailKey]?.trim() &&
      formData[roleConfig.passwordKey]?.trim(),
    [formData, roleConfig],
  );

  function handleRoleChange(role) {
    const nextRoleConfig = ROLE_CONFIG[role];

    setSearchParams({ role });
    setFormData(createInitialFormData(nextRoleConfig.registerFields));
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
    const name = formData[roleConfig.nameKey]?.trim() ?? '';
    const phone = formData[roleConfig.phoneKey]?.trim() ?? '';
    const email = formData[roleConfig.emailKey]?.trim() ?? '';
    const password = formData[roleConfig.passwordKey]?.trim() ?? '';

    if (name.length < 2) {
      nextErrors[roleConfig.nameKey] = 'Name must contain at least 2 characters.';
    }

    if (!isValidPhone(phone)) {
      nextErrors[roleConfig.phoneKey] = 'Enter a valid 10 digit Indian phone number.';
    }

    if (!isValidEmail(email)) {
      nextErrors[roleConfig.emailKey] = 'Enter a valid email address.';
    }

    if (!password) {
      nextErrors[roleConfig.passwordKey] = 'Password is required.';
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
      await apiClient.post(roleConfig.registerEndpoint, cleanPayload(formData));
      toast.success(
        `${roleConfig.label} registered successfully. Redirecting to login...`,
        toastForRole(activeRole),
      );
      setFormData(createInitialFormData(roleConfig.registerFields));
      window.setTimeout(() => navigate(`/login?role=${activeRole}`), 900);
    } catch (error) {
      toast.error(extractErrorMessage(error), toastForRole(activeRole));
    } finally {
      setIsSubmitting(false);
    }
  }

  return (
    <AuthLayout
      contentKey={`register-${activeRole}`}
      eyebrow={roleConfig.registerEyebrow}
      role={activeRole}
      subtitle={roleConfig.registerSubtitle}
      title={roleConfig.registerTitle}
    >
      <form
        className={`form-stack animated-form role-form role-${activeRole}`}
        key={`register-card-${activeRole}`}
        onSubmit={handleSubmit}
      >
        <RoleSwitcher activeRole={activeRole} onRoleChange={handleRoleChange} />

        <div className="form-header" key={`register-form-${activeRole}`}>
          <h2>{roleConfig.label} Registration</h2>
          <p>Enter the valid account details.</p>
        </div>

        <div className="dynamic-fields">
          {roleConfig.registerFields.map((field) => (
            <label className={field.type === 'password' ? 'full-span' : ''} key={field.name}>
              {field.label}
              {field.type === 'select' ? (
                <select
                  aria-invalid={Boolean(fieldErrors[field.name])}
                  name={field.name}
                  onChange={handleChange}
                  value={formData[field.name]}
                >
                  <option value="">Select {field.label.toLowerCase()}</option>
                  {field.options.map((option) => (
                    <option key={option} value={option}>
                      {option}
                    </option>
                  ))}
                </select>
              ) : (
                <input
                  aria-invalid={Boolean(fieldErrors[field.name])}
                  autoComplete={field.type === 'password' ? 'new-password' : undefined}
                  min={field.type === 'number' ? '1' : undefined}
                  name={field.name}
                  onChange={handleChange}
                  placeholder={field.placeholder}
                  type={field.type}
                  value={formData[field.name]}
                />
              )}
              {fieldErrors[field.name] ? (
                <span className="field-error">{fieldErrors[field.name]}</span>
              ) : null}
            </label>
          ))}
        </div>

        <button className="primary-button" disabled={!isFormReady || isSubmitting} type="submit">
          {isSubmitting ? 'Registering...' : 'Register'}
        </button>

        <p className="switch-link">
          Already registered? <Link to={`/login?role=${activeRole}`}>Login</Link>
        </p>
      </form>
    </AuthLayout>
  );
}

export default Register;
