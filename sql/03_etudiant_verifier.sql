-- =====================================================================
-- 03_etudiant_verifier.sql
-- À exécuter par l'ÉTUDIANT avec SON compte (F5 ou F9 ligne par ligne).
-- =====================================================================

-- Qui suis-je ? Dans quelle base ?
SELECT USER AS mon_compte,
       SYS_CONTEXT('USERENV', 'CON_NAME')    AS base,
       SYS_CONTEXT('USERENV', 'SERVER_HOST') AS serveur
FROM   dual;

-- Mes droits (reçus via ROLE_BIBLIO) et mon quota
SELECT * FROM session_privs ORDER BY privilege;
SELECT tablespace_name, max_bytes / 1024 / 1024 AS quota_mo FROM user_ts_quotas;

-- Mes tables (ETUDIANTS apparaît après le 1er lancement de l'application)
SELECT table_name FROM user_tables;

-- Les inscriptions enregistrées par l'application JavaFX
SELECT * FROM ETUDIANTS ORDER BY ID;

-- Nombre d'inscrits par filière
SELECT FILIERE, COUNT(*) AS NB
FROM   ETUDIANTS
GROUP  BY FILIERE;
