/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;
import java.util.*;
import entity.Produit;

public interface ProduitDAO {
    int ajouter(Produit produit);
    void modifier(Produit produit);
    void supprimer(int id);
    Produit findById(int id);
    List<Produit> findAll();
    List<Produit> findByType(String type);
}
