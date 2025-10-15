const pool = require('./db');

const housesData = [
  {
    name: 'Gryffindor',
    color: '#D72631',
    emblem: '🦁',
  },
  {
    name: 'Slytherin',
    color: '#2A7F62',
    emblem: '🐍',
  },
  {
    name: 'Ravenclaw',
    color: '#2535AA',
    emblem: '🦅',
  },
  {
    name: 'Hufflepuff',
    color: '#FFD600',
    emblem: '🦡',
  },
];

async function setup() {
  await pool.query('CREATE TABLE IF NOT EXISTS houses (id SERIAL PRIMARY KEY, name TEXT, color TEXT, emblem TEXT, points INT DEFAULT 0)');
  await pool.query('CREATE TABLE IF NOT EXISTS events (id SERIAL PRIMARY KEY, house_id INT REFERENCES houses(id) ON DELETE CASCADE, points INT, description TEXT, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)');
  // Check if already seeded
  const { rows } = await pool.query('SELECT COUNT(*) FROM houses');
  if (parseInt(rows[0].count, 10) === 0) {
    for (const h of housesData)
      await pool.query('INSERT INTO houses (name, color, emblem, points) VALUES ($1, $2, $3, 0)', [
        h.name, h.color, h.emblem,
      ]);
    console.log('Seeded four houses');
  }
  else {
    console.log('Houses already seeded');
  }
}
setup().then(() => process.exit()).catch(e => { console.error(e); process.exit(1); });
