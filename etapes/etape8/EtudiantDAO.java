
package be.bloc3.biblio1.dao;

import be.bloc3.biblio1.config.JpaUtil;
import be.bloc3.biblio1.model.Etudiant;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;


// ======================================================
// DAO : ACCÈS AUX DONNÉES DES ÉTUDIANTS
// ======================================================

public class EtudiantDAO {


    // --------------------------------------------------
    // 1. AJOUTER UN ÉTUDIANT
    // --------------------------------------------------

    public void ajouter(Etudiant etudiant) {

        EntityManager em = JpaUtil.getEntityManager();

        EntityTransaction transaction = em.getTransaction();

        try {

            // Début de la transaction
            transaction.begin();

            // Enregistrement de l'étudiant
            em.persist(etudiant);

            // Validation définitive
            transaction.commit();

        } catch (RuntimeException e) {

            // Annuler si une erreur survient
            if (transaction.isActive()) {
                transaction.rollback();
            }

            throw e;

        } finally {

            // Toujours fermer l'EntityManager
            em.close();
        }
    }


    // --------------------------------------------------
    // 2. RÉCUPÉRER TOUS LES ÉTUDIANTS
    // --------------------------------------------------

    public List<Etudiant> trouverTous() {

        EntityManager em = JpaUtil.getEntityManager();

        try {

            // JPQL : on utilise le nom de la classe Etudiant,
            // pas le nom de la table SQL ETUDIANTS.

            return em.createQuery(
                    "SELECT e FROM Etudiant e ORDER BY e.nom, e.prenom",
                    Etudiant.class
            ).getResultList();

        } finally {

            em.close();
        }
    }


    // --------------------------------------------------
    // 3. RECHERCHER PAR NUMÉRO
    // --------------------------------------------------

    public Etudiant trouverParNumero(String numero) {

        EntityManager em = JpaUtil.getEntityManager();

        try {

            List<Etudiant> resultat = em.createQuery(
                            "SELECT e FROM Etudiant e WHERE e.numero = :numero",
                            Etudiant.class
                    )
                    .setParameter("numero", numero)
                    .getResultList();

            return resultat.isEmpty() ? null : resultat.get(0);

        } finally {

            em.close();
        }
    }


}
