import { useEffect, useState } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import * as api from '../api/endpoints';

export default function Checkout() {
  const { bookingId } = useParams();
  const navigate = useNavigate();

  const [booking, setBooking] = useState(null);
  const [method, setMethod] = useState('CARD');
  const [cardNumber, setCardNumber] = useState('');
  const [upiId, setUpiId] = useState('');
  const [loading, setLoading] = useState(true);
  const [paying, setPaying] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState(null);

  useEffect(() => {
    api.getMyBookings()
      .then((res) => {
        const found = res.data.find((b) => String(b.id) === String(bookingId));
        setBooking(found || null);
      })
      .finally(() => setLoading(false));
  }, [bookingId]);

  const handlePay = async (e) => {
    e.preventDefault();
    setError('');
    setPaying(true);
    try {
      const res = await api.payForBooking({
        bookingId: Number(bookingId),
        method,
        cardNumber: method === 'CARD' ? cardNumber : undefined,
        upiId: method === 'UPI' ? upiId : undefined,
      });
      setSuccess(res.data);
    } catch (err) {
      setError(err.response?.data?.message || 'Payment failed. Please try again.');
    } finally {
      setPaying(false);
    }
  };

  if (loading) return <p className="page-loading">Loading booking…</p>;
  if (!booking) return <p className="page-empty">Booking not found.</p>;

  if (success) {
    return (
      <div className="container" style={styles.wrap}>
        <div className="card" style={{ ...styles.card, textAlign: 'center' }}>
          <div style={styles.successMark}>✓</div>
          <h2 style={{ marginTop: 16 }}>Booking confirmed</h2>
          <p className="helper-text" style={{ marginTop: 8 }}>
            Transaction {success.transactionId} · ${Number(success.amount).toFixed(2)} charged
          </p>
          <button className="btn btn-primary" style={{ marginTop: 24 }} onClick={() => navigate('/my-bookings')}>
            View my bookings
          </button>
        </div>
      </div>
    );
  }

  return (
    <div className="container" style={styles.wrap}>
      <div className="card" style={styles.card}>
        <span className="eyebrow">Step 2 of 2</span>
        <h2 style={{ marginTop: 8 }}>Confirm & pay</h2>

        <div style={styles.summary}>
          <div style={styles.summaryRow}><span>Room</span><span>{booking.roomType} #{booking.roomNumber}</span></div>
          <div style={styles.summaryRow}><span>Check-in</span><span>{booking.checkIn}</span></div>
          <div style={styles.summaryRow}><span>Check-out</span><span>{booking.checkOut}</span></div>
          <div style={{ ...styles.summaryRow, ...styles.summaryTotal }}>
            <span>Total due</span><span>${Number(booking.totalPrice).toFixed(2)}</span>
          </div>
        </div>

        <form onSubmit={handlePay} style={{ marginTop: 24 }}>
          <div className="field">
            <label>Payment method</label>
            <select value={method} onChange={(e) => setMethod(e.target.value)}>
              <option value="CARD">Credit / Debit Card</option>
              <option value="UPI">UPI</option>
              <option value="NET_BANKING">Net Banking</option>
            </select>
          </div>

          {method === 'CARD' && (
            <div className="field">
              <label>Card number</label>
              <input value={cardNumber} onChange={(e) => setCardNumber(e.target.value)}
                placeholder="4242 4242 4242 4242" maxLength={19} required />
            </div>
          )}
          {method === 'UPI' && (
            <div className="field">
              <label>UPI ID</label>
              <input value={upiId} onChange={(e) => setUpiId(e.target.value)}
                placeholder="yourname@upi" required />
            </div>
          )}

          <p className="helper-text">
            This is a simulated payment for demo purposes — no real charge is made.
          </p>

          {error && <p className="error-text">{error}</p>}

          <button type="submit" className="btn btn-primary" style={{ width: '100%', marginTop: 8 }} disabled={paying}>
            {paying ? 'Processing…' : `Pay $${Number(booking.totalPrice).toFixed(2)}`}
          </button>
        </form>
      </div>
    </div>
  );
}

const styles = {
  wrap: { display: 'flex', justifyContent: 'center', padding: '64px 20px' },
  card: { padding: 40, width: '100%', maxWidth: 460 },
  summary: { background: 'var(--marble)', borderRadius: 8, padding: 18, marginTop: 20 },
  summaryRow: { display: 'flex', justifyContent: 'space-between', fontSize: 14, marginBottom: 8, color: 'var(--charcoal-soft)' },
  summaryTotal: { fontWeight: 700, color: 'var(--ink)', fontSize: 16, borderTop: '1px solid var(--marble-dim)', paddingTop: 10, marginBottom: 0 },
  successMark: {
    width: 56, height: 56, borderRadius: '50%', background: 'var(--sage)', color: '#fff',
    display: 'flex', alignItems: 'center', justifyContent: 'center', fontSize: 28, margin: '0 auto',
  },
};
