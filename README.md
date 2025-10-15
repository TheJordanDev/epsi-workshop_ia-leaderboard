# 🏆 Coupe des Quatre Maisons - Tableau des Scores

> **Workshop EPSI - Défi "100% IA"**  
> Ce projet a été entièrement développé en utilisant uniquement l'intelligence artificielle (GitHub Copilot) sans écrire une seule ligne de code manuellement.

## 📋 Table des matières

- [À propos du projet](#-à-propos-du-projet)
- [Contexte du Workshop](#-contexte-du-workshop)
- [Architecture](#-architecture)
- [Technologies utilisées](#-technologies-utilisées)
- [Installation et lancement](#-installation-et-lancement)
- [Tests et Coverage](#-tests-et-coverage)
- [Documentation](#-documentation)
- [Master Prompt pour LLM](#-master-prompt-pour-llm)

---

## 🎯 À propos du projet

Application de gestion de tableau des scores pour les quatre maisons d'une école de magie, inspirée de l'univers Harry Potter. Le système permet de :

- ✨ Créer et gérer des maisons (nom, couleur, emblème)
- 📊 Suivre les points de chaque maison en temps réel
- 🏅 Afficher un classement dynamique
- 📝 Enregistrer un historique des événements (ajout/retrait de points)
- 🎨 Interface Android moderne en Jetpack Compose
- 🔄 Synchronisation avec une API REST backend

---

## 🎓 Contexte du Workshop

### Défi EPSI : Développement 100% IA

Ce projet a été réalisé dans le cadre d'un **Workshop EPSI** avec une contrainte particulière :

> **🤖 Aucune ligne de code ne doit être écrite manuellement**  
> **Tout doit être généré par une IA (GitHub Copilot, ChatGPT, Claude, etc.)**

### Objectifs pédagogiques

1. **Maîtriser l'art du prompt engineering** - Apprendre à communiquer efficacement avec une IA
2. **Comprendre les limites et forces de l'IA** - Savoir quand l'IA excelle et où elle nécessite de la supervision
3. **Développer une architecture robuste** - Même avec l'IA, maintenir de bonnes pratiques
4. **Atteindre 80% de test coverage** - Prouver que l'IA peut générer du code testé et maintenable

### Résultats obtenus

- ✅ **Backend**: 89.62% de coverage (61 tests)
- ✅ **Android**: 78% de coverage (43 tests)
- ✅ **Application fonctionnelle** avec API REST complète
- ✅ **Documentation exhaustive** générée par IA
- ✅ **Architecture propre** (MVVM, Repository Pattern, Clean Architecture)

---

## 🏗️ Architecture

### Backend (Node.js + Express + PostgreSQL)

```
backend/
├── src/
│   ├── app.js              # Configuration Express
│   ├── db.js               # Connexion PostgreSQL
│   ├── models/             # Modèles de données
│   │   ├── house.js
│   │   └── event.js
│   └── routes/             # Routes API REST
│       ├── houses.js
│       └── events.js
└── test/                   # Tests unitaires (Jest)
    ├── houses.test.js
    ├── events.test.js
    └── models.test.js
```

### Android (Kotlin + Jetpack Compose)

```
android/app/src/main/java/fr/thejordan/coupedesquatresmaisons/
├── data/
│   ├── model/              # Modèles de données
│   ├── remote/             # API Retrofit
│   └── repository/         # Repository Pattern
├── ui/
│   ├── screen/             # Écrans Compose
│   ├── theme/              # Thème Material3
│   └── navigation/         # Navigation
├── viewmodel/              # ViewModels MVVM
└── util/                   # Utilitaires (parsing erreurs)
```

---

## 💻 Technologies utilisées

### Backend
- **Runtime**: Node.js 18+
- **Framework**: Express.js
- **Database**: PostgreSQL 15+
- **Tests**: Jest + Supertest
- **Validation**: express-validator
- **CORS**: cors middleware

### Android
- **Language**: Kotlin 1.9+
- **UI**: Jetpack Compose + Material3
- **Architecture**: MVVM
- **Network**: Retrofit2 + OkHttp
- **Async**: Kotlin Coroutines
- **DI**: Manual (constructor injection)
- **Tests**: JUnit 4 + MockK + Coroutines Test

### DevOps
- **Git**: Version control
- **Coverage**: JaCoCo (Android) + Jest Coverage (Backend)
- **Documentation**: Markdown

---

## 🚀 Installation et lancement

### Prérequis

- Node.js 18+ et npm
- PostgreSQL 15+
- Android Studio Hedgehog+ (pour Android)
- JDK 11+

### Backend

```bash
# 1. Installer les dépendances
cd backend
npm install

# 2. Créer la base de données PostgreSQL
psql -U postgres
CREATE DATABASE hogwarts;
\q

# 3. Configurer les variables d'environnement
cp .env.example .env
# Éditer .env avec vos credentials PostgreSQL

# 4. Initialiser la base de données
npm run init-db

# 5. (Optionnel) Seed avec des données de test
npm run seed

# 6. Lancer le serveur
npm start
# Serveur disponible sur http://localhost:3000
```

### Android

```bash
# 1. Ouvrir le projet dans Android Studio
# File > Open > Sélectionner le dossier 'android'

# 2. Configurer l'URL de l'API
# Dans RetrofitClient.kt, vérifier que BASE_URL pointe vers votre backend
# Pour émulateur: http://10.0.2.2:3000
# Pour device physique: http://[IP_DE_VOTRE_PC]:3000

# 3. Sync Gradle et Build
# Android Studio > Build > Make Project

# 4. Run l'application
# Shift+F10 ou cliquer sur le bouton Run
```

---

## 🧪 Tests et Coverage

### Backend

```bash
cd backend

# Lancer tous les tests
npm test

# Tests avec coverage
npm run test:coverage

# Rapport HTML dans: coverage/lcov-report/index.html
```

**Résultats**: 
- ✅ 18 tests passent
- ✅ 89.62% statements
- ✅ 88.88% branches
- ✅ 94.11% functions
- ✅ 90.09% lines

### Android

```bash
cd android

# Lancer tous les tests unitaires
./gradlew test

# Tests avec rapport de coverage JaCoCo
./gradlew jacocoTestReport

# Rapport HTML dans: app/build/reports/jacoco/jacocoTestReport/html/index.html
```

**Résultats**:
- ✅ 43 tests passent
- ✅ 78% instructions coverage
- ✅ 82% ViewModels
- ✅ 100% Repository
- ✅ 69% Utils

### Script rapide (Windows PowerShell)

```powershell
cd android
.\run-tests.ps1
```

---

## 📚 Documentation

- 📖 [API Documentation](backend/API_DOCUMENTATION.md) - Endpoints REST détaillés
- 🧪 [Backend Tests Documentation](backend/TESTS_DOCUMENTATION.md) - Guide des tests backend
- 📱 [Android Tests Documentation](android/TESTS_DOCUMENTATION.md) - Guide des tests Android
- 📊 [Résumé des Tests](RESUME_TESTS.md) - Vue d'ensemble du coverage

---

## 🤖 Master Prompt pour LLM

Salut ! J’aimerais que tu m’aides à réaliser une application complète de tableau des scores
pour quatre maisons (style Harry Potter), avec un backend API REST et une application Android.
Je veux quelque chose de simple, propre et maintenable, en privilégiant les bonnes pratiques,
et avec des tests qui atteignent au moins 80% de couverture.

Voici ce que j’attends globalement :

1) Fonctionnalités principales
- Gérer des maisons (nom, couleur, emblème, total de points)
- Ajouter/retirer des points via des « événements » avec une description
- Voir l’historique des événements d’une maison
- Afficher un classement des maisons (trié par points)

2) Backend (Node.js + Express + PostgreSQL)
- API REST simple et cohérente (CRUD maisons, gestion d’événements de points)
- Validation des données et gestion d’erreurs JSON claires
- Connexion PostgreSQL et script(s) d’initialisation/seed
- Variables d’environnement (.env) pour la config
- Tests unitaires/d’intégration (Jest + Supertest) avec une base de TEST séparée
- Couverture de tests ≥ 80% et exécution stable (éviter les conditions de course)
- Scripts npm pour lancer, tester et générer le coverage

3) Application Android (Kotlin + Jetpack Compose)
- Architecture simple type MVVM + Repository
- Appels réseau avec Retrofit + Coroutines
- Écrans principaux : classement, détail d’une maison (avec historique), création/édition d’une maison
- États de chargement/erreur/succès propres et messages d’erreur lisibles
- Navigation simple entre les écrans
- Tests unitaires (JUnit, MockK, Coroutines Test) pour Repository, ViewModels et utilitaires
- Couverture de tests élevée (≈80%) en excluant au besoin les écrans UI pur

4) Qualité, outillage et docs
- Fichier .gitignore adapté (Node.js + Android)
- Rapport(s) de couverture (Jest pour backend, JaCoCo pour Android)
- README clair (installation, lancement, tests) et une doc API concise
- Brève doc expliquant les choix d’architecture et comment exécuter les tests

Contraintes et attentes
- Tout le code, les tests et la documentation sont générés par toi (l’IA). Si une info manque,
  propose une option raisonnable et explique ton choix.
- Donne des fichiers complets et directement exploitables (évite les extraits ellipsés).
- Fournis des instructions simples pour installer, lancer, tester et consulter les rapports de coverage.
- Assure-toi que l’environnement de test n’écrit pas dans la base de production.

Livrables attendus
- Un backend fonctionnel avec tests et coverage
- Une app Android compilable avec tests et coverage
- La documentation minimale pour que je puisse tout lancer rapidement
- Des décisions techniques expliquées brièvement (sans entrer dans le micro-détail)
```

Astuce: n’hésite pas à adapter cette prompt (URL du backend, contraintes d’outillage, etc.) selon ton contexte.

---

## 📄 Licence

Ce projet est réalisé dans un cadre pédagogique (Workshop EPSI).

---

## 🎓 Leçons apprises

### Ce qui fonctionne bien avec l'IA

1. **Architecture bien définie** : Plus le prompt est structuré, meilleur est le résultat
2. **Tests TDD** : Demander les tests AVANT le code améliore la qualité
3. **Itération** : L'IA s'améliore avec le feedback ("corrige cette erreur...")
4. **Documentation** : L'IA excelle à générer des docs exhaustives
5. **Patterns établis** : MVVM, Repository, Clean Arch sont bien connus

### Limites rencontrées

1. **Cohérence globale** : L'IA peut oublier des décisions prises plus tôt
2. **Erreurs subtiles** : Parfois génère du code qui compile mais a des bugs logiques
3. **Tests de timing** : Les tests avec `isLoading` sont délicats à générer
4. **Configuration complexe** : Gradle/JaCoCo nécessitent plusieurs itérations
5. **Dépendances versions** : L'IA peut suggérer des versions obsolètes

### Recommandations

- ✅ **Diviser en petites tâches** : Une feature = un prompt
- ✅ **Vérifier chaque génération** : Compiler et tester immédiatement
- ✅ **Garder le contexte** : Rappeler les décisions importantes dans chaque prompt
- ✅ **Être précis** : Spécifier packages, imports, versions
- ✅ **Demander des tests** : Ne jamais générer du code sans tests
- ✅ **Documenter** : Demander à l'IA de documenter son propre code

---

## 🚀 Aller plus loin

### Améliorations possibles

- [ ] Tests UI avec Compose Testing
- [ ] Tests E2E avec Espresso
- [ ] CI/CD avec GitHub Actions
- [ ] Dockerisation du backend
- [ ] Authentification JWT
- [ ] WebSocket pour temps réel
- [ ] Dark mode Android
- [ ] Export CSV des événements
- [ ] Notifications push

---

**Fait avec 🤖 et ❤️ par l'IA pour l'EPSI Workshop**
