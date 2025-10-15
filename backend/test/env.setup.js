// Charger les variables d'environnement de test avant tous les autres modules
const path = require('path');
const dotenv = require('dotenv');

// Charger .env.test pour les tests
dotenv.config({ path: path.resolve(__dirname, '../.env.test') });
