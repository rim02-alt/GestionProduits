/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entity;


import javax.persistence.*;

@Entity
@Table(name = "produit")
public class Produit {
    
    // attributs
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    private String code;
    private String libelle;
    private String type;
    
    @Column(name = "quantite_stock")
    private int qtiteStock;
    
    @Column(name = "disponibilite")
    private boolean disp;

    public Produit() {}
    public Produit(String code, String libelle, String type, int quantiteStock, boolean disponibilite) {
    this.code = code;
    this.libelle = libelle;
    this.type = type;
    this.qtiteStock = quantiteStock;
    this.disp = disponibilite;
}
    // getters et setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getQtiteStock() {
        return qtiteStock;
    }

    public void setQtiteStock(int qtiteStock) {
        this.qtiteStock = qtiteStock;
    }

    public boolean isDisp() {
        return disp;
    }

    public void setDisp(boolean disp) {
        this.disp = disp;
    }
    
    
    
    
}

