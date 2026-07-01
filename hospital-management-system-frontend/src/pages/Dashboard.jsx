import { Navigate, useNavigate, useParams } from 'react-router-dom';
import { clearSession, getUserEmail, getUserRole } from '../auth/authStorage.js';
import { normalizeRole, ROLE_CONFIG } from '../auth/roleConfig.js';

const modulesByRole = {
  doctor: [
    { title: 'Appointments', detail: 'Review assigned appointments and patient visit context.' },
    { title: 'Prescriptions', detail: 'Create prescriptions after clinical consultation.' },
    { title: 'Patient Records', detail: 'Track clinical history and treatment progress.' },
  ],
  patient: [
    { title: 'Appointments', detail: 'Book, view, and track your hospital appointments.' },
    { title: 'Prescriptions', detail: 'Access prescriptions shared by your doctor.' },
    { title: 'Payments', detail: 'Review bills and discharge payment status.' },
  ],
  owner: [
    { title: 'Branches', detail: 'Monitor hospital branches and operational coverage.' },
    { title: 'Resources', detail: 'Track rooms, ambulance availability, and hospital capacity.' },
    { title: 'Finance', detail: 'Review payments, revenue, and discharge gatekeeping.' },
  ],
};

function Dashboard() {
  const navigate = useNavigate();
  const { role } = useParams();
  const userEmail = getUserEmail();
  const savedRole = normalizeRole(getUserRole());
  const routeRole = normalizeRole(role);
  const userRole = role ? routeRole : savedRole;
  const roleLabel = ROLE_CONFIG[userRole].label;
  const modules = modulesByRole[userRole];

  if (role && routeRole !== savedRole) {
    return <Navigate to={`/dashboard/${savedRole}`} replace />;
  }

  function handleLogout() {
    clearSession();
    navigate('/login', { replace: true });
  }

  return (
    <main className="dashboard-page">
      <nav className="topbar">
        <div className="brand-lockup dark">
          <span className="brand-mark" aria-hidden="true">
            H
          </span>
          <span>Enterprise HMS</span>
        </div>
        <button className="secondary-button" onClick={handleLogout} type="button">
          Logout
        </button>
      </nav>

      <section className="dashboard-hero">
        <p>Secured workspace</p>
        <h1>{roleLabel} dashboard</h1>
        <span>
          {userEmail
            ? `Signed in as ${userEmail}. Manage hospital work from one secured command center.`
            : 'Manage hospital work from one secured command center.'}
        </span>
      </section>

      <section className="module-grid" aria-label="Next hospital modules">
        {modules.map((module) => (
          <article className="module-card" key={module.title}>
            <h2>{module.title}</h2>
            <p>{module.detail}</p>
          </article>
        ))}
      </section>
    </main>
  );
}

export default Dashboard;
