module.exports = {
  testEnvironment: 'node',
  testMatch: ['**/test/**/*.test.js'],
  setupFilesAfterEnv: ['<rootDir>/test/setup.js'],
  setupFiles: ['<rootDir>/test/env.setup.js'],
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
  maxWorkers: 1, // Exécuter les tests séquentiellement pour éviter les race conditions
};
