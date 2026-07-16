import { useEffect, useState } from 'react';
import * as api from '../../api/endpoints';

const emptyForm = {
  roomNumber: '', type: '', description: '', pricePerNight: '', capacity: 1, amenities: '', imageUrl: '', available: true,
};

export default function ManageRooms() {
  const [rooms, setRooms] = useState([]);
  const [loading, setLoading] = useState(true);
  const [form, setForm] = useState(emptyForm);
  const [editingId, setEditingId] = useState(null);
  const [showForm, setShowForm] = useState(false);
  const [error, setError] = useState('');
  const [saving, setSaving] = useState(false);

  const load = () => {
    setLoading(true);
    api.adminGetRooms().then((res) => setRooms(res.data)).finally(() => setLoading(false));
  };

  useEffect(load, []);

  const update = (key) => (e) => {
    const value = e.target.type === 'checkbox' ? e.target.checked : e.target.value;
    setForm((f) => ({ ...f, [key]: value }));
  };

  const startCreate = () => {
    setForm(emptyForm);
    setEditingId(null);
    setShowForm(true);
    setError('');
  };

  const startEdit = (room) => {
    setForm({ ...room });
    setEditingId(room.id);
    setShowForm(true);
    setError('');
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setSaving(true);
    setError('');
    try {
      const payload = { ...form, pricePerNight: Number(form.pricePerNight), capacity: Number(form.capacity) };
      if (editingId) {
        await api.adminUpdateRoom(editingId, payload);
      } else {
        await api.adminCreateRoom(payload);
      }
      setShowForm(false);
      load();
    } catch (err) {
      setError(err.response?.data?.message || 'Could not save room.');
    } finally {
      setSaving(false);
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm('Delete this room? This cannot be undone.')) return;
    await api.adminDeleteRoom(id);
    load();
  };

  return (
    <div>
      <div style={styles.header}>
        <h3 style={{ margin: 0 }}>{rooms.length} room{rooms.length !== 1 ? 's' : ''}</h3>
        <button className="btn btn-primary" onClick={startCreate}>+ Add room</button>
      </div>

      {showForm && (
        <form onSubmit={handleSubmit} className="card" style={styles.form}>
          <h4 style={{ marginTop: 0 }}>{editingId ? 'Edit room' : 'New room'}</h4>
          <div style={styles.formGrid}>
            <div className="field">
              <label>Room number</label>
              <input value={form.roomNumber} required onChange={update('roomNumber')} />
            </div>
            <div className="field">
              <label>Type</label>
              <input value={form.type} required placeholder="Single, Double, Suite…" onChange={update('type')} />
            </div>
            <div className="field">
              <label>Price / night ($)</label>
              <input type="number" min="0" step="0.01" value={form.pricePerNight} required onChange={update('pricePerNight')} />
            </div>
            <div className="field">
              <label>Capacity</label>
              <input type="number" min="1" value={form.capacity} required onChange={update('capacity')} />
            </div>
          </div>
          <div className="field">
            <label>Description</label>
            <textarea rows={3} value={form.description} onChange={update('description')} />
          </div>
          <div className="field">
            <label>Amenities (comma separated)</label>
            <input value={form.amenities} onChange={update('amenities')} placeholder="Free WiFi, Mini Bar, TV" />
          </div>
          <div className="field">
            <label>Image URL</label>
            <input value={form.imageUrl} onChange={update('imageUrl')} placeholder="https://…" />
          </div>
          <div className="field" style={{ flexDirection: 'row', alignItems: 'center', gap: 8 }}>
            <input type="checkbox" checked={!!form.available} onChange={update('available')} style={{ width: 'auto' }} />
            <label style={{ margin: 0 }}>Available for booking</label>
          </div>

          {error && <p className="error-text">{error}</p>}

          <div style={{ display: 'flex', gap: 12, marginTop: 8 }}>
            <button type="submit" className="btn btn-primary" disabled={saving}>
              {saving ? 'Saving…' : 'Save room'}
            </button>
            <button type="button" className="btn btn-ghost" style={{ color: 'var(--ink)', border: '1px solid var(--marble-dim)' }}
              onClick={() => setShowForm(false)}>
              Cancel
            </button>
          </div>
        </form>
      )}

      {loading ? <p className="page-loading">Loading rooms…</p> : (
        <table style={styles.table}>
          <thead>
            <tr style={styles.trHead}>
              <th style={styles.th}>Room</th>
              <th style={styles.th}>Type</th>
              <th style={styles.th}>Price</th>
              <th style={styles.th}>Capacity</th>
              <th style={styles.th}>Status</th>
              <th style={styles.th}></th>
            </tr>
          </thead>
          <tbody>
            {rooms.map((r) => (
              <tr key={r.id} style={styles.tr}>
                <td style={styles.td}>#{r.roomNumber}</td>
                <td style={styles.td}>{r.type}</td>
                <td style={styles.td}>${Number(r.pricePerNight).toFixed(2)}</td>
                <td style={styles.td}>{r.capacity}</td>
                <td style={styles.td}>
                  <span className={`status-pill ${r.available ? 'status-CONFIRMED' : 'status-CANCELLED'}`}>
                    {r.available ? 'Available' : 'Unavailable'}
                  </span>
                </td>
                <td style={{ ...styles.td, textAlign: 'right' }}>
                  <button className="btn btn-ghost" style={{ color: 'var(--ink)', border: '1px solid var(--marble-dim)', padding: '6px 12px', fontSize: 11, marginRight: 8 }}
                    onClick={() => startEdit(r)}>Edit</button>
                  <button className="btn btn-danger" style={{ padding: '6px 12px', fontSize: 11 }}
                    onClick={() => handleDelete(r.id)}>Delete</button>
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
  form: { padding: 24, marginBottom: 24 },
  formGrid: { display: 'grid', gridTemplateColumns: '1fr 1fr', gap: 16 },
  table: { width: '100%', borderCollapse: 'collapse' },
  trHead: { borderBottom: '2px solid var(--marble-dim)' },
  th: { textAlign: 'left', padding: '10px 8px', fontSize: 12, textTransform: 'uppercase', letterSpacing: '0.05em', color: 'var(--charcoal-soft)' },
  tr: { borderBottom: '1px solid var(--marble-dim)' },
  td: { padding: '14px 8px', fontSize: 14 },
};
