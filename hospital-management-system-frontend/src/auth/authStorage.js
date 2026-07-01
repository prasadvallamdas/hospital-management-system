const TOKEN_KEY = 'hospital_jwt';
const USER_EMAIL_KEY = 'hospital_user_email';
const USER_ROLE_KEY = 'hospital_user_role';

export function saveSession({ token, email, role }) {
  localStorage.setItem(TOKEN_KEY, token);

  if (email) {
    localStorage.setItem(USER_EMAIL_KEY, email);
  }

  if (role) {
    localStorage.setItem(USER_ROLE_KEY, role);
  }
}

export function getToken() {
  return localStorage.getItem(TOKEN_KEY);
}

export function getUserEmail() {
  return localStorage.getItem(USER_EMAIL_KEY);
}

export function getUserRole() {
  return localStorage.getItem(USER_ROLE_KEY);
}

export function clearSession() {
  localStorage.removeItem(TOKEN_KEY);
  localStorage.removeItem(USER_EMAIL_KEY);
  localStorage.removeItem(USER_ROLE_KEY);
}

export function isAuthenticated() {
  return Boolean(getToken());
}
