/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import entity.Produit;
import java.net.URL;
import java.util.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.SimpleStringProperty;
import service.ProduitService;


public class ProduitController implements Initializable {
    
    @FXML
    private TextField searchField;
    @FXML
    private TextField codeField;
    @FXML
    private TextField libelleField;
    @FXML
    private TextField stockField;
    @FXML
    private ComboBox<String> typeCombo;
    @FXML
    private CheckBox dispCheck;
    @FXML
    private TableView<Produit> produitTable;
    @FXML
    private TableColumn<Produit, Integer> colId;
    @FXML
    private TableColumn<Produit, String> colCode;
    @FXML
    private TableColumn<Produit, String> colLibelle;
    @FXML
    private TableColumn<Produit, String> colType;
    @FXML
    private TableColumn<Produit, Integer> colStock;
    @FXML
    private TableColumn<Produit, Boolean> colDispo;
    @FXML
    private TableColumn<Produit, String> colCategorie;
    @FXML private Button addButton, updateButton, deleteButton, refreshButton, searchButton;
    
    // service
    private ProduitService service;
    
    // constructeur
    public ProduitController() {
        service = new ProduitService();
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // on remplit la ComboBox
    typeCombo.getItems().addAll("Homme", "Femme", "Enfant");
    typeCombo.setValue("Homme");
    
    // on lie les colonnes aux attributs de Produit
    colId.setCellValueFactory(new PropertyValueFactory<>("id"));
    colCode.setCellValueFactory(new PropertyValueFactory<>("code"));
    colLibelle.setCellValueFactory(new PropertyValueFactory<>("libelle"));
    colType.setCellValueFactory(new PropertyValueFactory<>("type"));
    colStock.setCellValueFactory(new PropertyValueFactory<>("qtiteStock"));
    colDispo.setCellValueFactory(new PropertyValueFactory<>("disp"));
    
    // on s'attaque à la colonne virtuelle Catégorie (calculée à partir du libellé)
    colCategorie.setCellValueFactory(cellData -> 
        new SimpleStringProperty(getCategorie(cellData.getValue().getLibelle()))
    );
    
    
    
    // on charge ensuite la liste des produits
    refreshProduits();
    
    // on fait une sélection dans la table → pré-remplit le formulaire
    produitTable.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> {
        if (selected != null) {
            codeField.setText(selected.getCode());
            libelleField.setText(selected.getLibelle());
            stockField.setText(String.valueOf(selected.getQtiteStock()));
            typeCombo.setValue(selected.getType());
            dispCheck.setSelected(selected.isDisp());
        }
    });
    
        addButton.setOnAction(e -> addButtonAction());
        updateButton.setOnAction(e -> updateButtonAction());
        deleteButton.setOnAction(e -> deleteButtonAction());
        refreshButton.setOnAction(e -> refreshButtonAction());
        searchButton.setOnAction(e -> searchButtonAction());
    }   
    
    private String getCategorie(String libelle) {
    if (libelle == null) return "Autre";
    String l = libelle.toLowerCase();
    if (l.contains("t-shirt") || l.contains("chemise") || l.contains("veste") || l.contains("pull")) return "Haut";
    if (l.contains("jean") || l.contains("jupe") || l.contains("short")) return "Bas";
    if (l.contains("basket") || l.contains("botte") || l.contains("sandale")) return "Chaussures";
    if (l.contains("ceinture") || l.contains("sac") || l.contains("écharpe")) return "Accessoires";
    return "Autre";
    }
    
    private void refreshProduits() {
    produitTable.getItems().setAll(service.findAll());
    }
    
    @FXML
    private void addButtonAction() {
        try {
            String code = codeField.getText();
            String libelle = libelleField.getText();
            int stock = Integer.parseInt(stockField.getText());
            String type = typeCombo.getValue();
            boolean dispo = dispCheck.isSelected();

            Produit p = new Produit(code, libelle, type, stock, dispo);
            int id = service.ajouterProduit(p);

            if (id != -1) {
                refreshProduits();
                codeField.clear();
                libelleField.clear();
                stockField.clear();
                typeCombo.setValue("Homme");
                dispCheck.setSelected(true);
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Erreur lors de l'ajout");
                alert.showAndWait();
            }
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Le stock doit être un nombre");
            alert.showAndWait();
        }
    }
    
    @FXML
    private void updateButtonAction() {
        Produit selected = produitTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Veuillez sélectionner un produit à modifier");
            alert.showAndWait();
            return;
        }

        try {
            selected.setCode(codeField.getText());
            selected.setLibelle(libelleField.getText());
            selected.setQtiteStock(Integer.parseInt(stockField.getText()));
            selected.setType(typeCombo.getValue());
            selected.setDisp(dispCheck.isSelected());

            boolean ok = service.modifierProduit(selected);
            if (ok) {
                refreshProduits();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Erreur lors de la modification!");
                alert.showAndWait();
            }
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Le stock doit être un nombre");
            alert.showAndWait();
        }
    }
    
    @FXML
    private void deleteButtonAction() {
        Produit selected = produitTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Veuillez sélectionner un produit à supprimer.");
            alert.showAndWait();
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setContentText("Supprimer définitivement " + selected.getLibelle() + " ?");
        if (confirm.showAndWait().get() == ButtonType.OK) {
            boolean ok = service.supprimerProduit(selected.getId());
            if (ok) {
                refreshProduits();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Erreur lors de la suppression.");
                alert.showAndWait();
            }
        }
    }
    
    @FXML
    private void searchButtonAction() {
        String mot = searchField.getText().toLowerCase();
        if (mot == null || mot.trim().isEmpty()) {
            refreshProduits();
            return;
        }

        List<Produit> tous = service.findAll();
        List<Produit> filtres = new ArrayList<>();
        for (Produit p : tous) {
            if (p.getLibelle().toLowerCase().contains(mot) || 
                p.getType().toLowerCase().contains(mot)) {
                filtres.add(p);
            }
        }
        produitTable.getItems().setAll(filtres);
    }
    
    @FXML
    private void refreshButtonAction() {
        refreshProduits();
    }
    
    
}
