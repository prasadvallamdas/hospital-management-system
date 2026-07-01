export const ROLE_KEYS = {
  doctor: 'doctor',
  patient: 'patient',
  owner: 'owner',
};

export const ROLE_OPTIONS = [
  {
    key: ROLE_KEYS.doctor,
    label: 'Doctor',
  },
  {
    key: ROLE_KEYS.patient,
    label: 'Patient',
  },
  {
    key: ROLE_KEYS.owner,
    label: 'Owner',
  },
];

export const ROLE_THEME = {
  [ROLE_KEYS.doctor]: {
    accent: '#60a5fa',
    accentHover: '#93c5fd',
    text: '#061f35',
  },
  [ROLE_KEYS.patient]: {
    accent: '#86efac',
    accentHover: '#bbf7d0',
    text: '#052e16',
  },
  [ROLE_KEYS.owner]: {
    accent: '#ef4444',
    accentHover: '#f87171',
    text: '#111827',
  },
};

export const ROLE_CONFIG = {
  [ROLE_KEYS.doctor]: {
    label: 'Doctor',
    loginEyebrow: 'Doctor access',
    loginTitle: 'Sign in to your clinical workspace',
    loginSubtitle: 'Review appointments, manage prescriptions, and continue patient care.',
    registerEyebrow: 'Doctor onboarding',
    registerTitle: 'Register a doctor account',
    registerSubtitle: 'Create a clinical profile for appointments, prescriptions, and care teams.',
    registerEndpoint: '/doctors',
    emailKey: 'doctorEmail',
    passwordKey: 'doctorPassword',
    nameKey: 'doctorName',
    phoneKey: 'doctorPhone',
    registerFields: [
      { name: 'doctorName', label: 'Name', type: 'text', placeholder: 'Enter name' },
      { name: 'doctorPhone', label: 'Phone', type: 'tel', placeholder: 'Enter phone number' },
      { name: 'doctorEmail', label: 'Email', type: 'email', placeholder: 'Enter email' },
      {
        name: 'doctorPassword',
        label: 'Password',
        type: 'password',
        placeholder: 'Create password',
      },
    ],
  },
  [ROLE_KEYS.patient]: {
    label: 'Patient',
    loginEyebrow: 'Patient access',
    loginTitle: 'Sign in to your patient workspace',
    loginSubtitle: 'View appointments, prescriptions, rooms, and discharge billing.',
    registerEyebrow: 'Patient onboarding',
    registerTitle: 'Register a patient account',
    registerSubtitle: 'Create a patient profile for appointments, prescriptions, rooms, and discharge.',
    registerEndpoint: '/patients',
    emailKey: 'patientEmail',
    passwordKey: 'patientPassword',
    nameKey: 'patientName',
    phoneKey: 'patientPhone',
    registerFields: [
      { name: 'patientName', label: 'Name', type: 'text', placeholder: 'Enter name' },
      { name: 'patientPhone', label: 'Phone', type: 'tel', placeholder: 'Enter phone number' },
      { name: 'patientEmail', label: 'Email', type: 'email', placeholder: 'Enter email' },
      {
        name: 'patientPassword',
        label: 'Password',
        type: 'password',
        placeholder: 'Create password',
      },
    ],
  },
  [ROLE_KEYS.owner]: {
    label: 'Owner',
    loginEyebrow: 'Owner access',
    loginTitle: 'Sign in to your owner console',
    loginSubtitle: 'Monitor branches, hospital resources, financial activity, and operations.',
    registerEyebrow: 'Owner onboarding',
    registerTitle: 'Register an owner account',
    registerSubtitle: 'Create an owner profile for hospital administration and resource control.',
    registerEndpoint: '/owners',
    emailKey: 'ownerEmail',
    passwordKey: 'ownerPassword',
    nameKey: 'ownerName',
    phoneKey: 'ownerPhone',
    registerFields: [
      { name: 'ownerName', label: 'Name', type: 'text', placeholder: 'Enter name' },
      { name: 'ownerPhone', label: 'Phone', type: 'tel', placeholder: 'Enter phone number' },
      { name: 'ownerEmail', label: 'Email', type: 'email', placeholder: 'Enter email' },
      {
        name: 'ownerPassword',
        label: 'Password',
        type: 'password',
        placeholder: 'Create password',
      },
    ],
  },
};

export function normalizeRole(role) {
  return ROLE_CONFIG[role] ? role : ROLE_KEYS.patient;
}
