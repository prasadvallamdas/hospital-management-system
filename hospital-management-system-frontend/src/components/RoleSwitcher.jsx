import { ROLE_OPTIONS } from '../auth/roleConfig.js';

function RoleSwitcher({ activeRole, onRoleChange }) {
  return (
    <div
      className={`role-switcher role-${activeRole}`}
      aria-label="Choose account type"
      role="tablist"
    >
      <span className="role-switcher-indicator" aria-hidden="true" />
      {ROLE_OPTIONS.map((role) => (
        <button
          aria-selected={activeRole === role.key}
          className={`${activeRole === role.key ? 'active' : ''} role-option-${role.key}`}
          key={role.key}
          onClick={() => onRoleChange(role.key)}
          role="tab"
          type="button"
        >
          {role.label}
        </button>
      ))}
    </div>
  );
}

export default RoleSwitcher;
