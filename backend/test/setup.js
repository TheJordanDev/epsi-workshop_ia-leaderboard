const { Pool } = require('pg');
const pool = require('../src/db');

// Fonction pour créer la base de données de test si elle n'existe pas
async function ensureTestDatabase() {
  // Connexion à la base postgres par défaut pour créer la base de test
  const adminPool = new Pool({
    user: process.env.POSTGRES_USER,
    host: process.env.POSTGRES_HOST,
    database: 'postgres', // Se connecter à la base postgres par défaut
    password: process.env.POSTGRES_PASSWORD,
    port: process.env.POSTGRES_PORT,
  });

  try {
    // Vérifier si la base de données existe
    const result = await adminPool.query(
      `SELECT 1 FROM pg_database WHERE datname = $1`,
      [process.env.POSTGRES_DB]
    );

    if (result.rows.length === 0) {
      // La base n'existe pas, la créer
      await adminPool.query(`CREATE DATABASE ${process.env.POSTGRES_DB}`);
      console.log(`✅ Base de données '${process.env.POSTGRES_DB}' créée`);
    }
  } catch (error) {
    console.error('Erreur lors de la création de la base de test:', error.message);
  } finally {
    await adminPool.end();
  }
}

// Initialiser les tables de test avant tous les tests
beforeAll(async () => {
  // Créer la base de données de test si elle n'existe pas
  await ensureTestDatabase();

  // Créer les tables si elles n'existent pas
  await pool.query(`
    CREATE TABLE IF NOT EXISTS houses (
      id SERIAL PRIMARY KEY,
      name TEXT NOT NULL,
      color TEXT NOT NULL,
      emblem TEXT NOT NULL,
      points INT DEFAULT 0
    )
  `);
  
  await pool.query(`
    CREATE TABLE IF NOT EXISTS events (
      id SERIAL PRIMARY KEY,
      house_id INT REFERENCES houses(id) ON DELETE CASCADE,
      points INT NOT NULL,
      description TEXT NOT NULL,
      created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    )
  `);
});

// Nettoyer toutes les données après chaque test
afterEach(async () => {
  // Supprimer tous les events et houses créés pendant les tests
  await pool.query('DELETE FROM events');
  await pool.query('DELETE FROM houses');
});

afterAll(async () => {
  await pool.end();
});
