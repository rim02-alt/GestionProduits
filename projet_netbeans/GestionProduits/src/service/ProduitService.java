/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

// logique métier
package service;
import java.util.*;
import entity.*;
import dao.*;

public class ProduitService {
    private ProduitDAO dao;
    
    public ProduitService() {
        dao = new ProduitDAOImpl();
    }
    
    public int ajouterProduit(Produit p) {
        int id = -1;
        if(p.getLibelle() == null || p.getLibelle().trim().isEmpty())
            return -1;
        else if(p.getQtiteStock() < 0)
            return -1;
        else if(p.getType() == null || p.getType().isEmpty()) 
            return -1;
        else 
            id = dao.ajouter(p);
        
        return id;
    }
    
    public boolean modifierProduit(Produit p) {
        if (p == null)
            return false;
        if(p.getLibelle() == null || p.getLibelle().trim().isEmpty())
            return false;
        else if(p.getQtiteStock() < 0)
            return false;
        else if(p.getType() == null || p.getType().isEmpty()) 
            return false;
        
        else { 
            try {
                dao.modifier(p);
                return true;
            } 
            catch (Exception e) {
                return false;
            }
        }
    }
    
    
    public boolean supprimerProduit(int id) {
        if(id <= 0)
            return false;
        else {
            try{
                dao.supprimer(id);
                return true;
            }
            catch(Exception e) {
                return false;
            }
        } 
    }
    
    public List<Produit> getProduitParType(String type) {
        if(type == null || type.isEmpty())
            return Collections.emptyList(); // va retourner une liste vide
        
        return dao.findByType(type);
    }
    
    public List<Produit> findAll() {
    return dao.findAll();
    }
    
}
