/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;
import java.util.*;
import entity.*;
import org.hibernate.*;
import org.hibernate.query.Query;

public class ProduitDAOImpl implements ProduitDAO {
    
    private SessionFactory sessionFactory;
    public ProduitDAOImpl() {
        sessionFactory = HibernateUtil.getSessionFactory();
    }
    
    @Override
    public int ajouter(Produit produit) {
       Session session = sessionFactory.openSession();
       Transaction tx = session.beginTransaction();
       int articleID = -1;
       try {
        articleID  = (int)session.save(produit);
        tx.commit();
        return articleID;
       }
       catch(Exception e) {
         tx.rollback();
         System.out.println("Echec de l'ajout du produit " + produit.getId());
       }
       finally {
           session.close();
       }
       return articleID; 
    }
    
    @Override
    public void modifier(Produit produit){
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        try{
            session.update(produit);
            System.out.println("Produit modifié avec succès");
            tx.commit();
        }
        catch(Exception e) {
            tx.rollback();
            System.out.println("Echec de la modification du produit " + produit.getId());
        }
        finally {
            session.close();
        }
    }
    
    @Override
    public void supprimer(int id){
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        try {
            Produit p = (Produit) session.get(Produit.class, id);
            if (p == null) {
                System.out.println("Produit avec l'ID " + id + " non trouvé");
                return; 
            }
            session.delete(p);
            System.out.println("Produit supprimé avec succès");
            tx.commit();
        }
        catch(Exception e) {
            tx.rollback();
            System.out.println("Echec de la suppression du produit");
        }
        finally {
            session.close();
        }
    }
    
    @Override
    public Produit findById(int id){
        Session session = sessionFactory.openSession();
        Produit p = session.get(Produit.class, id);
        session.close();
        return p;
        
    }
    
    @Override
    public List<Produit> findAll(){
        Session session = sessionFactory.openSession();
        List<Produit> liste = session.createQuery("FROM Produit", Produit.class).list();
        session.close();
        return liste;
    }
    
    @Override
    public List<Produit> findByType(String type) {
        Session session = sessionFactory.openSession();
        String hql = "FROM Produit WHERE type = :type";
        Query<Produit> hqlQ = session.createQuery(hql, Produit.class);
        hqlQ.setParameter("type", type);
        List<Produit> liste = hqlQ.list();
        session.close();
        return liste;
    }
}
