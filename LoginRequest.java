import { useEffect, useState } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import * as api from '../api/endpoints';
import { useAuth } from '../context/AuthContext';

export default function RoomDetail() {
  const { id } = useParams();
  const navigate = useNavigate();
  const { user } = useAuth();

  const [room, setRoom] = useState(null);
  const [loading, setLoading] = useState(true);
  const [checkIn, setCheckIn] = useState('');
  const [checkOut, setCheckOut] = useState('');
  const [guests, setGuests] = useState(1);
  const [error, setError] = useState('');
  const [submitting, setSubmitting] = useState(false);

  const today = new Date().toISOString().split('T')[0];

  useEffect(() => {
    api.getRoom(id).then((res) => {
      setRoom(res.data);
      setGuests(1);
    }).finally(() => setLoading(false));
  }, [id]);

  const nights = checkIn && checkOut
    ? Math.max(0, Math.round((new Date(checkOut) - new Date(checkIn)) / 86400000))
    : 0;
  const total = room ? (nights * Number(room.pricePerNight)).toFixed(2) : 0;

  const handleBook = async (e) => {
    e.preventDefault();
    setError('');

    if (!user) {
      navigate('/login', { state: { from: `/rooms/${id}` } });
      return;
    }

    if (nights <= 0) {
      setError('Please select a valid check-in and check-out date.');
      return;
    }

    setSubmitting(true);
    try {
      const res = await api.createBooking({ roomId: Number(id), checkIn, checkOut, guests: Number(guests) });
      navigate(`/checkout/${res.data.id}`);
    } catch (err) {
      setError(err.response?.data?.message || 'Could not create booking. Please try again.');
    } finally {
      setSubmitting(false);
    }
  };

  if (loading) return <p className="page-loading">Loading room…</p>;
  if (!room) return <p className="page-empty">Room not found.</p>;

  const amenities = (room.amenities || '').split(',').map((a) => a.trim()).filter(Boolean);

  return (
    <div className="container" style={{ padding: '48px 32px 96px' }}>
      <div style={styles.grid}>
        <div>
          <img src={room.imageUrl} alt={room.type} style={styles.image} />
          <div style={{ marginTop: 28 }}>
            <span className="eyebrow">Room #{room.roomNumber}</span>
            <h1 style={{ marginTop: 8 }}>{room.type}</h1>
            <p style={styles.desc}>{room.description}</p>

            <h4 style={{ marginTop: 32 }}>Amenities</h4>
            <div style={styles.tags}>
              {amenities.map((a) => <span key={a} style={styles.tag}>{a}</span>)}
            </div>
          </div>
        </div>

        <div className="card" style={styles.bookingCard}>
          <div style={styles.priceRow}>
            <span style={styles.priceAmount}>${Number(room.pricePerNight).toFixed(0)}</span>
            <span className="helper-text">/ night</span>
          </div>

          <form onSubmit={handleBook} style={{ marginTop: 20 }}>
            <div className="field">
              <label>Check-in</label>
              <input type="date" min={today} value={checkIn} required
                onChange={(e) => setCheckIn(e.target.value)} />
            </div>
            <div className="field">
              <label>Check-out</label>
              <input type="date" min={checkIn || today} value={checkOut} required
                onChange={(e) => setCheckOut(e.target.value)} />
            </div>
            <div className="field">
              <label>Guests (max {room.capacity})</label>
              <input type="number" min={1} max={room.capacity} value={guests}
                onChange={(e) => setGuests(e.target.value)} />
            </div>

            {nights > 0 && (
              <div style={styles.summary}>
                <div style={styles.summaryRow}>
                  <span>${Number(room.pricePerNight).toFixed(2)} × {nights} night{nights > 1 ? 's' : ''}</span>
                  <span>${total}</span>
                </div>
                <div style={{ ...styles.summaryRow, ...styles.summaryTotal }}>
                  <span>Total</span>
                  <span>${total}</span>
                </div>
              </div>
            )}

            {error && <p className="error-text">{error}</p>}

            <button type="submit" className="btn btn-primary" style={{ width: '100%', marginTop: 16 }} disabled={submitting}>
              {submitting ? 'Reserving…' : user ? 'Reserve now' : 'Log in to reserve'}
            </button>
            <p className="helper-text" style={{ marginTop: 12, textAlign: 'center' }}>
              You won't be charged yet — payment is confirmed on the next step.
            </p>
          </form>
        </div>
      </div>
    </div>
  );
}

const styles = {
  grid: { display: 'grid', gridTemplateColumns: '1.4fr 1fr', gap: 48, alignItems: 'start' },
  image: { width: '100%', height: 400, objectFit: 'cover', borderRadius: 8 },
  desc: { fontSize: 15.5, lineHeight: 1.7, color: 'var(--charcoal-soft)', marginTop: 14 },
  tags: { display: 'flex', gap: 8, flexWrap: 'wrap', marginTop: 12 },
  tag: {
    fontSize: 12,
    fontFamily: 'var(--font-mono)',
    color: 'var(--charcoal-soft)',
    border: '1px solid var(--marble-dim)',
    borderRadius: 4,
    padding: '5px 10px',
  },
  bookingCard: { padding: 28, position: 'sticky', top: 100 },
  priceRow: { display: 'flex', alignItems: 'baseline', gap: 6 },
  priceAmount: { fontFamily: 'var(--font-display)', fontSize: 30, fontWeight: 600, color: 'var(--ink)' },
  summary: { borderTop: '1px dashed var(--marble-dim)', marginTop: 16, paddingTop: 16 },
  summaryRow: { display: 'flex', justifyContent: 'space-between', fontSize: 14, marginBottom: 8, color: 'var(--charcoal-soft)' },
  summaryTotal: { fontWeight: 700, color: 'var(--ink)', fontSize: 16, borderTop: '1px solid var(--marble-dim)', paddingTop: 8 },
};
