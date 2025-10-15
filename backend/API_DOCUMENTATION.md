# Hogwarts Houses Backend 🏰

API REST Node.js/Express/PostgreSQL pour gérer un système de points entre maisons (style Poudlard).

## 📋 Table des matières

- [Installation](#installation)
- [Lancement rapide](#lancement-rapide)
- [Architecture](#architecture)
- [Documentation API](#documentation-api)
- [Tests](#tests)
- [Base de données](#base-de-données)

## 🚀 Installation

### Prérequis

- Node.js 18+ 
- PostgreSQL 14+
- Docker & Docker Compose (optionnel)

### Installation locale

```bash
npm install
```

### Configuration

Copier `.env.example` en `.env` et ajuster les variables :

```env
DATABASE_URL=postgresql://user:password@localhost:5432/hogwarts
PORT=4000
```

## 🏃 Lancement rapide

### Avec Docker (recommandé)

```bash
docker-compose up --build
```

### Sans Docker

```bash
# Démarrer PostgreSQL localement
# Créer la base de données
npm run seed    # Initialiser les tables et données
npm start       # Démarrer le serveur
```

L'API est accessible sur `http://localhost:4000/`

## 🏗️ Architecture

```
backend/
├── src/
│   ├── app.js           # Configuration Express
│   ├── db.js            # Pool PostgreSQL
│   ├── seed.js          # Initialisation DB
│   ├── models/
│   │   ├── house.js     # Modèle House (CRUD)
│   │   └── event.js     # Modèle Event (historique)
│   └── routes/
│       ├── houses.js    # Routes /houses
│       └── events.js    # Routes /events
├── test/
│   ├── houses.test.js   # Tests API houses
│   ├── events.test.js   # Tests API events
│   ├── models.test.js   # Tests modèles
│   └── setup.js         # Configuration tests
├── jest.config.js       # Configuration Jest
├── package.json
└── README.md
```

## 📚 Documentation API

### Houses (Maisons)

#### **GET** `/houses`
Récupère toutes les maisons avec leurs points.

**Réponse** `200 OK`
```json
[
  {
    "id": 1,
    "name": "Gryffindor",
    "color": "#D72631",
    "emblem": "🦁",
    "points": 120
  }
]
```

---

#### **GET** `/houses/:id`
Récupère une maison spécifique.

**Paramètres**
- `id` (path) : ID de la maison

**Réponse** `200 OK`
```json
{
  "id": 1,
  "name": "Gryffindor",
  "color": "#D72631",
  "emblem": "🦁",
  "points": 120
}
```

**Erreurs**
- `404 Not Found` : Maison introuvable

---

#### **GET** `/houses/:id/events`
Récupère l'historique des événements d'une maison.

**Paramètres**
- `id` (path) : ID de la maison

**Réponse** `200 OK`
```json
[
  {
    "id": 15,
    "house_id": 1,
    "points": 10,
    "description": "Devoir rendu à temps",
    "created_at": "2025-10-15T10:30:00.000Z"
  }
]
```

---

#### **POST** `/houses`
Crée une nouvelle maison.

**Corps de la requête**
```json
{
  "name": "TestHouse",
  "color": "#123456",
  "emblem": "🏠"
}
```

**Réponse** `201 Created`
```json
{
  "id": 5,
  "name": "TestHouse",
  "color": "#123456",
  "emblem": "🏠",
  "points": 0
}
```

**Erreurs**
- `400 Bad Request` : Champs manquants
- `500 Internal Server Error` : Erreur serveur

---

#### **PUT** `/houses/:id`
Modifie une maison existante.

**Paramètres**
- `id` (path) : ID de la maison

**Corps de la requête**
```json
{
  "name": "UpdatedHouse",
  "color": "#abcdef",
  "emblem": "🏡"
}
```

**Réponse** `200 OK`
```json
{
  "id": 5,
  "name": "UpdatedHouse",
  "color": "#abcdef",
  "emblem": "🏡",
  "points": 0
}
```

**Erreurs**
- `400 Bad Request` : Champs manquants
- `404 Not Found` : Maison introuvable
- `500 Internal Server Error` : Erreur serveur

---

#### **DELETE** `/houses/:id`
Supprime une maison (et tous ses événements via CASCADE).

**Paramètres**
- `id` (path) : ID de la maison

**Réponse** `204 No Content`

**Erreurs**
- `404 Not Found` : Maison introuvable
- `500 Internal Server Error` : Erreur serveur

---

### Events (Événements)

#### **GET** `/events`
Récupère tous les événements.

**Réponse** `200 OK`
```json
[
  {
    "id": 1,
    "house_id": 1,
    "points": 10,
    "description": "Devoir excellent",
    "created_at": "2025-10-15T10:30:00.000Z"
  }
]
```

---

#### **POST** `/events`
Crée un événement et met à jour automatiquement les points de la maison.

**Corps de la requête**
```json
{
  "house_id": 1,
  "points": 10,
  "description": "Devoir rendu à temps"
}
```

**Réponse** `201 Created`
```json
{
  "id": 15,
  "house_id": 1,
  "points": 10,
  "description": "Devoir rendu à temps",
  "created_at": "2025-10-15T10:30:00.000Z"
}
```

**Erreurs**
- `400 Bad Request` : Champs manquants (`house_id`, `points`, `description` requis)
- `500 Internal Server Error` : Erreur serveur

---

#### **DELETE** `/events/:id`
Supprime un événement.

**Paramètres**
- `id` (path) : ID de l'événement

**Réponse** `204 No Content`

**Erreurs**
- `404 Not Found` : Événement introuvable
- `500 Internal Server Error` : Erreur serveur

---

## 🧪 Tests

Le projet utilise **Jest** et **Supertest** pour les tests unitaires et d'intégration.

### Lancer les tests

```bash
npm test
```

### Coverage actuel

```
------------|---------|----------|---------|---------|
File        | % Stmts | % Branch | % Funcs | % Lines |
------------|---------|----------|---------|---------|
All files   |   89.62 |    88.88 |   94.11 |   90.09 |
 src        |      80 |       25 |       0 |   85.71 |
  app.js    |      80 |       25 |       0 |   85.71 |
 src/models |    92.3 |      100 |     100 |    92.3 |
  event.js  |   85.71 |      100 |     100 |   85.71 |
  house.js  |     100 |      100 |     100 |     100 |
 src/routes |   90.76 |      100 |     100 |   90.16 |
  events.js |   88.46 |      100 |     100 |      88 |
  houses.js |    92.3 |      100 |     100 |   91.66 |
------------|---------|----------|---------|---------|
```

**✅ Objectif 80% atteint !**

### Structure des tests

- **`test/houses.test.js`** (11 tests)
  - CRUD complet : GET, POST, PUT, DELETE
  - Cas d'erreur : 400, 404
  - Validation des champs

- **`test/events.test.js`** (5 tests)
  - GET, POST, DELETE
  - Cas d'erreur : 400, 404
  - Intégration avec houses

- **`test/models.test.js`** (2 tests)
  - Tests directs des modèles House et Event
  - Accès direct PostgreSQL

### Configuration Jest

```javascript
// jest.config.js
module.exports = {
  testEnvironment: 'node',
  testMatch: ['**/test/**/*.test.js'],
  setupFilesAfterEnv: ['<rootDir>/test/setup.js'],
  collectCoverage: true,
  collectCoverageFrom: ['src/**/*.js', '!src/db.js', '!src/seed.js'],
  coverageThreshold: {
    global: {
      branches: 80,
      functions: 80,
      lines: 80,
      statements: 80,
    },
  },
  testTimeout: 10000,
};
```

## 🗄️ Base de données

### Schéma PostgreSQL

```sql
-- Table houses
CREATE TABLE houses (
  id SERIAL PRIMARY KEY,
  name TEXT NOT NULL,
  color TEXT NOT NULL,
  emblem TEXT NOT NULL,
  points INT DEFAULT 0
);

-- Table events (avec clé étrangère CASCADE)
CREATE TABLE events (
  id SERIAL PRIMARY KEY,
  house_id INT REFERENCES houses(id) ON DELETE CASCADE,
  points INT NOT NULL,
  description TEXT NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Contraintes importantes

- **ON DELETE CASCADE** : Supprimer une maison supprime automatiquement tous ses événements
- **Transactions** : L'ajout d'un événement met à jour les points de la maison de manière atomique

### Seed (données initiales)

```bash
npm run seed
```

Crée 4 maisons par défaut :
- Gryffindor 🦁 (#D72631)
- Slytherin 🐍 (#2A7F62)
- Ravenclaw 🦅 (#2535AA)
- Hufflepuff 🦡 (#FFD600)

## 📦 Scripts disponibles

```bash
npm start       # Démarrer le serveur
npm run seed    # Initialiser la DB avec données de test
npm test        # Lancer les tests avec coverage
```

## 🔧 Technologies utilisées

- **Node.js** 18+
- **Express** 4.x (serveur web)
- **PostgreSQL** 14+ (base de données)
- **pg** (driver PostgreSQL)
- **Jest** 29.x (tests)
- **Supertest** 6.x (tests API)
- **cors** (gestion CORS)
- **dotenv** (variables d'environnement)

## 📝 Notes de développement

- Tous les endpoints retournent du JSON
- Les erreurs suivent le format `{ "error": "message" }`
- Le serveur démarre uniquement si exécuté directement (pas lors des tests)
- Le pool PostgreSQL est automatiquement fermé après les tests

---

**Développé avec ❤️ pour le Workshop EPSI**
