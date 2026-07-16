import { useState } from 'react';
import { Link, useNavigate, useLocation } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

export default function Login() {
  const { doLogin, error } = useAuth();
  const navigate = useNavigate();
  const location = useLocation();
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [loading, setLoading] = useState(false);

  const from = location.state?.from || '/';

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    const ok = await doLogin(email, password);
    setLoading(false);
    if (ok) navigate(from, { replace: true });
  };

  return (
    <div className="container" style={styles.wrap}>
      <div className="card" style={styles.card}>
        <span className="eyebrow">Welcome back</span>
        <h2 style={{ marginTop: 8 }}>Log in to Meridian</h2>

        <form onSubmit={handleSubmit} style={{ marginTop: 24 }}>
          <div className="field">
            <label>Email</label>
            <input type="email" value={email} required
              onChange={(e) => setEmail(e.target.value)} placeholder="you@example.com" />
          </div>
          <div className="field">
            <label>Password</label>
            <input type="password" value={password} required
              onChange={(e) => setPassword(e.target.value)} placeholder="••••••••" />
          </div>

          {error && <p className="error-text">{error}</p>}

          <button type="submit" className="btn btn-primary" style={{ width: '100%', marginTop: 8 }} disabled={loading}>
            {loading ? 'Logging in…' : 'Log in'}
          </button>
        </form>

        <p className="helper-text" style={{ marginTop: 20, textAlign: 'center' }}>
          New here? <Link to="/signup" style={{ color: 'var(--brass)', fontWeight: 600 }}>Create an account</Link>
        </p>

        <p className="helper-text" style={{ marginTop: 24, textAlign: 'center', fontFamily: 'var(--font-mono)', fontSize: 11 }}>
          Admin demo login: admin@hotel.com / Admin@123
        </p>
      </div>
    </div>
  );
}

const styles = {
  wrap: { display: 'flex', justifyContent: 'center', padding: '72px 20px' },
  card: { padding: 40, width: '100%', maxWidth: 420 },
};
