-- Script de nettoyage des données de test dans la base de développement
-- À utiliser si vous avez accumulé des données de test avant la nouvelle configuration

-- Supprimer tous les events et houses de test
DELETE FROM events WHERE house_id IN (
  SELECT id FROM houses 
  WHERE name LIKE '%Test%' 
     OR name LIKE '%Delete%' 
     OR name LIKE '%Update%' 
     OR name LIKE '%Event%' 
     OR name LIKE '%Get%' 
     OR name LIKE '%Model%' 
     OR name = 'Incomplete' 
     OR name = 'Ghost'
);

DELETE FROM houses 
WHERE name LIKE '%Test%' 
   OR name LIKE '%Delete%' 
   OR name LIKE '%Update%' 
   OR name LIKE '%Event%' 
   OR name LIKE '%Get%' 
   OR name LIKE '%Model%' 
   OR name = 'Incomplete' 
   OR name = 'Ghost';

-- Afficher les maisons restantes (devrait ne contenir que les 4 maisons de base)
SELECT * FROM houses ORDER BY id;
