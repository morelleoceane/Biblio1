-- =====================================================================
-- 02_etudiant_changer_mot_de_passe.sql
-- À exécuter par l'ÉTUDIANT, connecté avec SON compte (ex. ETU07). Touche F5.
--
-- Remplacer :
--   ETU07              par votre compte
--   Nouveau!Mdp2026    par votre nouveau mot de passe
--   Biblio07!2026      par votre mot de passe actuel
-- Les guillemets sont obligatoires si le mot de passe contient ! * # ...
--
-- APRÈS le changement : mettre à jour
--   1) la connexion SQL Developer (clic droit > Propriétés) ;
--   2) la ligne db.password du fichier db.properties du projet.
-- =====================================================================

ALTER USER ETU07 IDENTIFIED BY "Nouveau!Mdp2026" REPLACE "Biblio07!2026";
