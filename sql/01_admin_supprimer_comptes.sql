-- =====================================================================
-- 01_admin_supprimer_comptes.sql
-- RÉSERVÉ À L'ADMINISTRATEUR. Connexion SYSTEM, touche F5.
-- Fin d'année : supprime les comptes ETUxx, BIBLIODB et le rôle.
-- ATTENTION : supprime aussi TOUTES les tables de ces comptes.
-- =====================================================================

SET SERVEROUTPUT ON

BEGIN
    FOR u IN (SELECT username FROM dba_users
              WHERE username LIKE 'ETU%' OR username = 'BIBLIODB') LOOP
        EXECUTE IMMEDIATE 'DROP USER ' || u.username || ' CASCADE';
        DBMS_OUTPUT.PUT_LINE('Compte supprimé : ' || u.username);
    END LOOP;

    FOR r IN (SELECT role FROM dba_roles WHERE role = 'ROLE_BIBLIO') LOOP
        EXECUTE IMMEDIATE 'DROP ROLE ROLE_BIBLIO';
        DBMS_OUTPUT.PUT_LINE('Rôle supprimé : ROLE_BIBLIO');
    END LOOP;
END;
/
