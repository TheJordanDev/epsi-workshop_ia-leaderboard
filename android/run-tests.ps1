# Script pour lancer les tests Android avec coverage

Write-Host "🧪 Lancement des tests unitaires Android..." -ForegroundColor Cyan

# Nettoyer les anciens rapports
Write-Host "🧹 Nettoyage des anciens rapports..." -ForegroundColor Yellow
if (Test-Path "app/build/reports/tests") {
    Remove-Item -Recurse -Force "app/build/reports/tests"
}

# Lancer les tests avec coverage
Write-Host "▶️  Exécution des tests..." -ForegroundColor Green
.\gradlew test --info

# Vérifier le résultat
if ($LASTEXITCODE -eq 0) {
    Write-Host "✅ Tests réussis !" -ForegroundColor Green
    
    # Afficher le chemin du rapport
    $reportPath = Resolve-Path "app/build/reports/tests/testDebugUnitTest/index.html" -ErrorAction SilentlyContinue
    if ($reportPath) {
        Write-Host "📊 Rapport de tests disponible :" -ForegroundColor Cyan
        Write-Host $reportPath -ForegroundColor White
    }
} else {
    Write-Host "❌ Tests échoués" -ForegroundColor Red
    exit 1
}
