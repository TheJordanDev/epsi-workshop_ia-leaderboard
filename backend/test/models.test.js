const { Pool } = require('pg');
const pool = require('../src/db');

describe('Database Models', () => {
  it('House model: should insert and fetch a house', async () => {
    const res = await pool.query(
      'INSERT INTO houses (name, color, emblem, points) VALUES ($1, $2, $3, $4) RETURNING *',
      ['ModelTest', '#fff', '🏠', 0]
    );
    expect(res.rows[0].name).toBe('ModelTest');
    const fetch = await pool.query('SELECT * FROM houses WHERE id = $1', [res.rows[0].id]);
    expect(fetch.rows[0].name).toBe('ModelTest');
    await pool.query('DELETE FROM houses WHERE id = $1', [res.rows[0].id]);
  });

  it('Event model: should insert and fetch an event', async () => {
    const house = await pool.query(
      'INSERT INTO houses (name, color, emblem, points) VALUES ($1, $2, $3, $4) RETURNING *',
      ['EventModel', '#000', '🏠', 0]
    );
    const res = await pool.query(
      'INSERT INTO events (house_id, points, description) VALUES ($1, $2, $3) RETURNING *',
      [house.rows[0].id, 42, 'EventDesc']
    );
    expect(res.rows[0].points).toBe(42);
    const fetch = await pool.query('SELECT * FROM events WHERE id = $1', [res.rows[0].id]);
    expect(fetch.rows[0].description).toBe('EventDesc');
    await pool.query('DELETE FROM events WHERE id = $1', [res.rows[0].id]);
    await pool.query('DELETE FROM houses WHERE id = $1', [house.rows[0].id]);
  });
});
