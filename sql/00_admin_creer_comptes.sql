-- =====================================================================
-- 00_admin_creer_comptes.sql
-- RÉSERVÉ À L'ADMINISTRATEUR (enseignant).
-- À exécuter dans SQL Developer avec une connexion ADMINISTRATEUR
-- (SYSTEM) sur le service de la base, par ex. FREEPDB1.  Touche F5.
--
-- Ce script crée :
--   1) un RÔLE  ROLE_BIBLIO  qui regroupe les droits nécessaires au projet ;
--   2) le compte de démonstration  BIBLIODB  (utilisé par l'enseignant) ;
--   3) un compte par étudiant : ETU01, ETU02, ... ETUnn.
--
-- Rappel : sous Oracle, UN COMPTE = UN SCHÉMA. Chaque étudiant aura donc
-- sa propre table ETUDIANTS, sans gêner les autres.
-- =====================================================================

SET SERVEROUTPUT ON

-- 0) Vérifier qu'on est dans la bonne base (PDB) : doit afficher FREEPDB1
--    (ou le nom de la PDB de l'école), PAS CDB$ROOT.
SHOW CON_NAME;

-- ---------------------------------------------------------------------
-- 1) Le rôle ROLE_BIBLIO
-- Un rôle = un "paquet" de droits. On donne les droits au rôle,
-- puis le rôle aux comptes : un seul endroit à modifier.
-- ---------------------------------------------------------------------
DECLARE
    n NUMBER;
BEGIN
    SELECT COUNT(*) INTO n FROM dba_roles WHERE role = 'ROLE_BIBLIO';
    IF n = 0 THEN
        EXECUTE IMMEDIATE 'CREATE ROLE ROLE_BIBLIO';
    END IF;
END;
/

GRANT CREATE SESSION  TO ROLE_BIBLIO;   -- se connecter
GRANT CREATE TABLE    TO ROLE_BIBLIO;   -- créer des tables (Hibernate hbm2ddl=update)
GRANT CREATE SEQUENCE TO ROLE_BIBLIO;   -- créer des séquences
GRANT CREATE VIEW     TO ROLE_BIBLIO;   -- créer des vues

-- ---------------------------------------------------------------------
-- 2) Le compte de démonstration BIBLIODB
-- ---------------------------------------------------------------------
DROP USER IF EXISTS BIBLIODB CASCADE;

CREATE USER BIBLIODB IDENTIFIED BY "Projetbiblio2026*"
    DEFAULT TABLESPACE USERS
    TEMPORARY TABLESPACE TEMP
    QUOTA 100M ON USERS;            -- le quota se donne au COMPTE (pas au rôle)

GRANT ROLE_BIBLIO TO BIBLIODB;

-- ---------------------------------------------------------------------
-- 3) Un compte par étudiant : ETU01 ... ETU25
--    Mot de passe initial : Biblio + numéro + !2026   (ex. ETU07 -> Biblio07!2026)
--    Adapter "nb_etudiants" au nombre d'étudiants du groupe.
-- ---------------------------------------------------------------------
DECLARE
    nb_etudiants CONSTANT PLS_INTEGER := 25;
    compte VARCHAR2(30);
    mdp    VARCHAR2(30);
    n      NUMBER;
BEGIN
    FOR i IN 1 .. nb_etudiants LOOP
        compte := 'ETU' || LPAD(i, 2, '0');               -- ETU01, ETU02, ...
        mdp    := 'Biblio' || LPAD(i, 2, '0') || '!2026';  -- Biblio01!2026, ...

        -- Si le compte existe déjà, on le supprime avec ses tables (remise à zéro).
        SELECT COUNT(*) INTO n FROM dba_users WHERE username = compte;
        IF n > 0 THEN
            EXECUTE IMMEDIATE 'DROP USER ' || compte || ' CASCADE';
        END IF;

        EXECUTE IMMEDIATE 'CREATE USER ' || compte
                       || ' IDENTIFIED BY "' || mdp || '"'
                       || ' DEFAULT TABLESPACE USERS TEMPORARY TABLESPACE TEMP'
                       || ' QUOTA 50M ON USERS';
        EXECUTE IMMEDIATE 'GRANT ROLE_BIBLIO TO ' || compte;

        DBMS_OUTPUT.PUT_LINE('Compte créé : ' || compte || '  /  ' || mdp);
    END LOOP;
END;
/

-- 4) Contrôle : liste des comptes du projet
SELECT username, account_status, default_tablespace, created
FROM   dba_users
WHERE  username = 'BIBLIODB' OR username LIKE 'ETU%'
ORDER  BY username;
