import { useEffect, useState } from 'react';
import * as api from '../../api/endpoints';

const STATUSES = ['PENDING', 'CONFIRMED', 'CANCELLED', 'COMPLETED'];

export default function ManageBookings() {
  const [bookings, setBookings] = useState([]);
  const [loading, setLoading] = useState(true);
  const [busyId, setBusyId] = useState(null);
  const [filter, setFilter] = useState('ALL');

  const load = () => {
    setLoading(true);
    api.adminGetBookings().then((res) => setBookings(res.data)).finally(() => setLoading(false));
  };

  useEffect(load, []);

  const handleStatusChange = async (id, status) => {
    setBusyId(id);
    try {
      await api.adminUpdateBookingStatus(id, status);
      load();
    } finally {
      setBusyId(null);
    }
  };

  const visible = filter === 'ALL' ? bookings : bookings.filter((b) => b.status === filter);

  if (loading) return <p className="page-loading">Loading bookings…</p>;

  return (
    <div>
      <div style={styles.header}>
        <h3 style={{ margin: 0 }}>{visible.length} booking{visible.length !== 1 ? 's' : ''}</h3>
        <select value={filter} onChange={(e) => setFilter(e.target.value)} style={styles.filterSelect}>
          <option value="ALL">All statuses</option>
          {STATUSES.map((s) => <option key={s} value={s}>{s}</option>)}
        </select>
      </div>

      {visible.length === 0 ? (
        <p className="page-empty">No bookings match this filter.</p>
      ) : (
        <table style={styles.table}>
          <thead>
            <tr style={styles.trHead}>
              <th style={styles.th}>Guest</th>
              <th style={styles.th}>Room</th>
              <th style={styles.th}>Dates</th>
              <th style={styles.th}>Total</th>
              <th style={styles.th}>Payment</th>
              <th style={styles.th}>Status</th>
            </tr>
          </thead>
          <tbody>
            {visible.map((b) => (
              <tr key={b.id} style={styles.tr}>
                <td style={styles.td}>{b.userName}</td>
                <td style={styles.td}>{b.roomType} #{b.roomNumber}</td>
                <td style={styles.td}>{b.checkIn} → {b.checkOut}</td>
                <td style={styles.td}>${Number(b.totalPrice).toFixed(2)}</td>
                <td style={styles.td}>
                  <span className={`status-pill status-${b.paymentStatus}`}>{b.paymentStatus.replace('_', ' ')}</span>
                </td>
                <td style={styles.td}>
                  <select value={b.status} disabled={busyId === b.id}
                    onChange={(e) => handleStatusChange(b.id, e.target.value)}
                    style={styles.statusSelect}>
                    {STATUSES.map((s) => <option key={s} value={s}>{s}</option>)}
                  </select>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}

const styles = {
  header: { display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: 20 },
  filterSelect: { padding: '9px 12px', border: '1px solid var(--marble-dim)', borderRadius: 4, fontSize: 13 },
  table: { width: '100%', borderCollapse: 'collapse' },
  trHead: { borderBottom: '2px solid var(--marble-dim)' },
  th: { textAlign: 'left', padding: '10px 8px', fontSize: 12, textTransform: 'uppercase', letterSpacing: '0.05em', color: 'var(--charcoal-soft)' },
  tr: { borderBottom: '1px solid var(--marble-dim)' },
  td: { padding: '14px 8px', fontSize: 14 },
  statusSelect: { padding: '6px 10px', border: '1px solid var(--marble-dim)', borderRadius: 4, fontSize: 12 },
};
