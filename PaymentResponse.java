import { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

export default function Signup() {
  const { doSignup, error } = useAuth();
  const navigate = useNavigate();
  const [form, setForm] = useState({ name: '', email: '', password: '', phone: '' });
  const [loading, setLoading] = useState(false);

  const update = (key) => (e) => setForm((f) => ({ ...f, [key]: e.target.value }));

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    const ok = await doSignup(form.name, form.email, form.password, form.phone);
    setLoading(false);
    if (ok) navigate('/');
  };

  return (
    <div className="container" style={styles.wrap}>
      <div className="card" style={styles.card}>
        <span className="eyebrow">Get started</span>
        <h2 style={{ marginTop: 8 }}>Create your account</h2>

        <form onSubmit={handleSubmit} style={{ marginTop: 24 }}>
          <div className="field">
            <label>Full name</label>
            <input value={form.name} required onChange={update('name')} placeholder="Jordan Lee" />
          </div>
          <div className="field">
            <label>Email</label>
            <input type="email" value={form.email} required onChange={update('email')} placeholder="you@example.com" />
          </div>
          <div className="field">
            <label>Phone (optional)</label>
            <input value={form.phone} onChange={update('phone')} placeholder="+1 555 000 1234" />
          </div>
          <div className="field">
            <label>Password</label>
            <input type="password" value={form.password} required minLength={6}
              onChange={update('password')} placeholder="At least 6 characters" />
          </div>

          {error && <p className="error-text">{error}</p>}

          <button type="submit" className="btn btn-primary" style={{ width: '100%', marginTop: 8 }} disabled={loading}>
            {loading ? 'Creating account…' : 'Create account'}
          </button>
        </form>

        <p className="helper-text" style={{ marginTop: 20, textAlign: 'center' }}>
          Already have an account? <Link to="/login" style={{ color: 'var(--brass)', fontWeight: 600 }}>Log in</Link>
        </p>
      </div>
    </div>
  );
}

const styles = {
  wrap: { display: 'flex', justifyContent: 'center', padding: '72px 20px' },
  card: { padding: 40, width: '100%', maxWidth: 420 },
};
