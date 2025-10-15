const pool = require('../db');
async function getEventsByHouse(houseId) {
  const { rows } = await pool.query('SELECT * FROM events WHERE house_id = $1 ORDER BY created_at DESC', [houseId]);
  return rows;
}
async function addEvent({ house_id, points, description }) {
  // Transaction to add event & update house points
  const client = await pool.connect();
  try {
    await client.query('BEGIN');
    const eventInsert = await client.query(
      'INSERT INTO events(house_id, points, description) VALUES ($1, $2, $3) RETURNING *',
      [house_id, points, description]
    );
    await client.query('UPDATE houses SET points = points + $1 WHERE id = $2', [points, house_id]);
    await client.query('COMMIT');
    return eventInsert.rows[0];
  } catch (err) {
    await client.query('ROLLBACK');
    throw err;
  } finally {
    client.release();
  }
}
module.exports = { getEventsByHouse, addEvent };
