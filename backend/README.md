# Hogwarts Houses Backend# Hogwarts Houses Backend



Backend API pour la gestion d'un système de points entre maisons (style Poudlard).## Lancement rapide



## 🚀 Lancement rapide1. Copier `.env.example` en `.env` et régler si besoin

2. `docker-compose up --build`

```bash3. L’API est sur `http://localhost:4000/`

# Avec Docker (recommandé)

docker-compose up --build## Endpoints



# Sans Docker- `GET /houses` — liste des maisons

npm install- `GET /houses/{id}` — détail d’une maison

npm run seed    # Initialiser la DB- `GET /houses/{id}/events` — historique d’une maison

npm start       # Démarrer le serveur- `POST /events` — ajouter un événement dans cette forme :

```

L'API est accessible sur **http://localhost:4000**

## 📚 Documentation complète

- **[API_DOCUMENTATION.md](./API_DOCUMENTATION.md)** - Documentation complète de l'API REST (endpoints, paramètres, exemples)
- **[TESTS_DOCUMENTATION.md](./TESTS_DOCUMENTATION.md)** - Guide des tests unitaires et d'intégration (18 tests, 89% coverage)

## 🏗️ Technologies

- Node.js 18+ / Express 4.x
- PostgreSQL 14+
- Jest 29.x / Supertest 6.x

## 📦 Scripts

```bash
npm start       # Démarrer le serveur
npm run seed    # Initialiser la DB
npm test        # Lancer les tests avec coverage
```

## 🧪 Tests

**18 tests** | **Coverage: 89.62%** (statements), 88.88% (branches), 94.11% (functions)

### Configuration initiale

Les tests utilisent une base de données séparée `hogwarts_test` pour ne pas polluer votre base de développement.

**Créer la base de données de test (une seule fois) :**

```bash
# Se connecter à PostgreSQL
psql -U postgres

# Créer la base de test
CREATE DATABASE hogwarts_test;
\q
```

Les tables seront créées automatiquement au premier lancement des tests.

### Lancer les tests

```bash
npm test
```

**Note :** Les données de test sont automatiquement supprimées après chaque test ! Votre base de données reste propre. 🎉

Voir [TESTS_DOCUMENTATION.md](./TESTS_DOCUMENTATION.md) pour plus de détails.

## 🔗 Endpoints principaux

- `GET /houses` - Liste des maisons
- `POST /houses` - Créer une maison
- `PUT /houses/:id` - Modifier une maison
- `DELETE /houses/:id` - Supprimer une maison
- `GET /houses/:id/events` - Historique d'une maison
- `GET /events` - Liste des événements
- `POST /events` - Créer un événement
- `DELETE /events/:id` - Supprimer un événement

Voir [API_DOCUMENTATION.md](./API_DOCUMENTATION.md) pour la documentation complète.

---

**Développé avec ❤️ pour le Workshop EPSI**
