const pool = require('../db');
async function getAllHouses() {
  const { rows } = await pool.query('SELECT * FROM houses ORDER BY id');
  return rows;
}
async function getHouse(id) {
  const { rows } = await pool.query('SELECT * FROM houses WHERE id = $1', [id]);
  return rows[0];
}
async function createHouse(name, emblem, color) {
  const { rows } = await pool.query(
    'INSERT INTO houses (name, emblem, color, points) VALUES ($1, $2, $3, 0) RETURNING *',
    [name, emblem, color]
  );
  return rows[0];
}

async function updateHouse(id, name, emblem, color) {
  const { rows } = await pool.query(
    'UPDATE houses SET name = $1, emblem = $2, color = $3 WHERE id = $4 RETURNING *',
    [name, emblem, color, id]
  );
  return rows[0];
}

async function deleteHouse(id) {
  const { rowCount } = await pool.query('DELETE FROM houses WHERE id = $1', [id]);
  return rowCount > 0;
}

module.exports = { getAllHouses, getHouse, createHouse, updateHouse, deleteHouse };
