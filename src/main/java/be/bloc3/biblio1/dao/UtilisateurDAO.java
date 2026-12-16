package be.bloc3.biblio1.dao;

import be.bloc3.biblio1.config.JpaUtil;
import be.bloc3.biblio1.model.Etudiant;
import be.bloc3.biblio1.model.Utilisateur;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class UtilisateurDAO {

    //AJOUTER UN UTILISATEUR
    public void ajouter (Utilisateur utilisateur) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.persist(utilisateur);
            tx.commit();
        }
        catch (RuntimeException ex) {
            if(tx.isActive()) tx.rollback();

            throw ex;
        }
        finally {
            em.close();
        }
    }

     //RECUPERER TOUS LES UTILISATEURS
    public List<Utilisateur> lister() {
        EntityManager em = JpaUtil.getEntityManager();

        try {
            return em.createQuery(
                    "SELECT u FROM Utilisateur u ORDER BY u.nom,u.prenom",
                    Utilisateur.class
            ).getResultList();
        }
        finally {
            em.close();
        }
    }

    //TROUVER PAR IDENTIFIANT

    public Utilisateur trouverParId(int identifiant) {
        EntityManager em = JpaUtil.getEntityManager();

        try {


            List<Utilisateur> resultat = em.createQuery(
                            "SELECT u FROM Utilisateur u WHERE u.identifiant =: identifiant",
                            Utilisateur.class
                    )
                    .setParameter("identifiant", identifiant)
                    .getResultList();

            return resultat.isEmpty() ? null : resultat.get(0);
        }
        finally {
            em.close();
        }
    }

    //SUPPRIMER UN UTILISATEUR
    public void delete(Utilisateur utilisateur) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Utilisateur utilisateur1 = em.find(Utilisateur.class,utilisateur.getIdentifiant());
           if(utilisateur1 != null) {
               em.remove(utilisateur1);
           }
            tx.commit();
        }catch (RuntimeException e){
            if(tx.isActive()) tx.rollback();
        }
        finally {
            em.close();
        }
    }


    //MODIFIER UN UITILISATEUR
    public void modifier(Utilisateur utilisateur) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.merge(utilisateur);
            tx.commit();
        }catch (RuntimeException e){
            if(tx.isActive()) tx.rollback();
            throw e;
        }
        finally {
            em.close();
        }
    }


}
