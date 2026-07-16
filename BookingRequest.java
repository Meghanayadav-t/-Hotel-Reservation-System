import { useState } from 'react';
import { useNavigate } from 'react-router-dom';

export default function Home() {
  const navigate = useNavigate();
  const [checkIn, setCheckIn] = useState('');
  const [checkOut, setCheckOut] = useState('');
  const [guests, setGuests] = useState(2);

  const today = new Date().toISOString().split('T')[0];

  const handleSearch = (e) => {
    e.preventDefault();
    const params = new URLSearchParams();
    if (checkIn) params.set('checkIn', checkIn);
    if (checkOut) params.set('checkOut', checkOut);
    if (guests) params.set('guests', guests);
    navigate(`/rooms?${params.toString()}`);
  };

  return (
    <div>
      <section style={styles.hero}>
        <div className="container" style={styles.heroInner}>
          <div style={styles.heroText}>
            <span className="eyebrow">Est. reservations, reimagined</span>
            <h1 style={styles.h1}>A quiet room, exactly<br />when you need it.</h1>
            <p style={styles.sub}>
              Meridian holds thirty-two rooms across six categories — no overbooking,
              no surprises at the desk. Check availability and confirm in minutes.
            </p>
          </div>

          <form onSubmit={handleSearch} className="card" style={styles.searchCard}>
            <div style={styles.ledgerLabel}>— Check availability —</div>
            <div style={styles.searchRow}>
              <div className="field" style={{ flex: 1, marginBottom: 0 }}>
                <label>Check-in</label>
                <input type="date" min={today} value={checkIn}
                  onChange={(e) => setCheckIn(e.target.value)} required />
              </div>
              <div className="field" style={{ flex: 1, marginBottom: 0 }}>
                <label>Check-out</label>
                <input type="date" min={checkIn || today} value={checkOut}
                  onChange={(e) => setCheckOut(e.target.value)} required />
              </div>
              <div className="field" style={{ width: 110, marginBottom: 0 }}>
                <label>Guests</label>
                <input type="number" min={1} max={10} value={guests}
                  onChange={(e) => setGuests(e.target.value)} />
              </div>
            </div>
            <button type="submit" className="btn btn-primary" style={{ width: '100%', marginTop: 18 }}>
              Search rooms
            </button>
          </form>
        </div>
      </section>

      <section className="container" style={styles.features}>
        {[
          { label: 'No hidden fees', desc: 'The price you see at search is the price you pay at checkout.' },
          { label: 'Free cancellation', desc: 'Change your mind before check-in — cancel from your account anytime.' },
          { label: 'Six room categories', desc: 'From single rooms to the Presidential Suite, sized for how you travel.' },
        ].map((f) => (
          <div key={f.label} style={styles.featureCard}>
            <div style={styles.featureDivider} />
            <h4 style={styles.featureTitle}>{f.label}</h4>
            <p style={styles.featureDesc}>{f.desc}</p>
          </div>
        ))}
      </section>
    </div>
  );
}

const styles = {
  hero: { background: 'var(--ink)', padding: '90px 0 140px', position: 'relative' },
  heroInner: { display: 'grid', gridTemplateColumns: '1fr', gap: 48, alignItems: 'start' },
  heroText: { maxWidth: 640 },
  h1: {
    color: 'var(--marble)',
    fontSize: 'clamp(36px, 5vw, 56px)',
    lineHeight: 1.08,
    margin: '14px 0 20px',
  },
  sub: { color: 'rgba(239,234,225,0.72)', fontSize: 16, lineHeight: 1.6, maxWidth: 480 },
  searchCard: {
    padding: 28,
    marginTop: -20,
    maxWidth: 720,
  },
  ledgerLabel: {
    fontFamily: 'var(--font-mono)',
    fontSize: 11,
    letterSpacing: '0.1em',
    color: 'var(--charcoal-soft)',
    textTransform: 'uppercase',
    marginBottom: 16,
  },
  searchRow: { display: 'flex', gap: 16, flexWrap: 'wrap' },
  features: {
    display: 'grid',
    gridTemplateColumns: 'repeat(auto-fit, minmax(220px, 1fr))',
    gap: 32,
    padding: '64px 32px',
  },
  featureCard: {},
  featureDivider: { width: 32, height: 3, background: 'var(--brass)', marginBottom: 16 },
  featureTitle: { fontSize: 17, margin: '0 0 8px' },
  featureDesc: { fontSize: 14, color: 'var(--charcoal-soft)', lineHeight: 1.6, margin: 0 },
};
