import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

export default function Navbar() {
  const { user, logout, isAdmin } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/');
  };

  return (
    <header style={styles.header}>
      <div className="container" style={styles.inner}>
        <Link to="/" style={styles.brand}>
          <span style={styles.brandMark}>M</span>
          <span>Meridian</span>
        </Link>

        <nav style={styles.nav}>
          <Link to="/rooms" style={styles.link}>Rooms</Link>
          {user && <Link to="/my-bookings" style={styles.link}>My Bookings</Link>}
          {isAdmin && <Link to="/admin" style={styles.link}>Admin</Link>}
        </nav>

        <div style={styles.actions}>
          {user ? (
            <>
              <span style={styles.userName}>{user.name.split(' ')[0]}</span>
              <button className="btn btn-ghost" onClick={handleLogout}>Log out</button>
            </>
          ) : (
            <>
              <Link to="/login" style={styles.link}>Log in</Link>
              <Link to="/signup" className="btn btn-primary" style={{ padding: '10px 20px' }}>
                Sign up
              </Link>
            </>
          )}
        </div>
      </div>
    </header>
  );
}

const styles = {
  header: {
    background: 'var(--ink)',
    position: 'sticky',
    top: 0,
    zIndex: 50,
  },
  inner: {
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'space-between',
    height: 76,
  },
  brand: {
    display: 'flex',
    alignItems: 'center',
    gap: 10,
    fontFamily: 'var(--font-display)',
    fontSize: 22,
    fontWeight: 600,
    color: 'var(--marble)',
  },
  brandMark: {
    display: 'inline-flex',
    alignItems: 'center',
    justifyContent: 'center',
    width: 32,
    height: 32,
    borderRadius: '50%',
    background: 'var(--brass)',
    color: 'var(--ink)',
    fontSize: 16,
  },
  nav: { display: 'flex', gap: 32 },
  link: {
    color: 'var(--marble)',
    fontSize: 14,
    fontWeight: 500,
    opacity: 0.85,
  },
  actions: { display: 'flex', alignItems: 'center', gap: 16 },
  userName: { color: 'var(--marble)', fontSize: 14, fontWeight: 600 },
};
