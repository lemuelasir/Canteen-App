package myapp.controllers;

import java.util.ArrayList;
import java.util.List;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import myapp.database.MenuDAO;
import myapp.models.CartItem;
import myapp.models.MenuItem;
import myapp.utils.SceneSwitcher;

public class MenuController {
    
    @FXML
    private VBox menuContainer;
    
    @FXML
    private Label cartCountLabel;
    
    private MenuDAO menuDAO = new MenuDAO();
    public static List<CartItem> cart = new ArrayList<>();
    
    @FXML
    public void initialize() {
        loadMenuItems();
        updateCartCount();
    }
    
    private void loadMenuItems() {
        List<MenuItem> items = menuDAO.getAllAvailableItems();
        for (MenuItem item : items) {
            HBox itemBox = createMenuItemBox(item);
            menuContainer.getChildren().add(itemBox);
        }
    }
    
    private HBox createMenuItemBox(MenuItem item) {
        HBox box = new HBox(20);
        box.setPadding(new Insets(10));
        box.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e0e0e0; -fx-border-radius: 5; -fx-background-radius: 5;");
        
        Label nameLabel = new Label(item.getName());
        nameLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        nameLabel.setPrefWidth(200);
        
        Label priceLabel = new Label("₹" + String.format("%.2f", item.getPrice()));
        priceLabel.setStyle("-fx-font-size: 14px;");
        priceLabel.setPrefWidth(100);
        
        Button addButton = new Button("Add to Cart");
        addButton.setOnAction(e -> addToCart(item));
        
        box.getChildren().addAll(nameLabel, priceLabel, addButton);
        return box;
    }
    
    private void addToCart(MenuItem item) {
        for (CartItem cartItem : cart) {
            if (cartItem.getMenuItem().getId() == item.getId()) {
                cartItem.setQuantity(cartItem.getQuantity() + 1);
                updateCartCount();
                showAlert("Success", item.getName() + " added to cart");
                return;
            }
        }
        cart.add(new CartItem(item, 1));
        updateCartCount();
        showAlert("Success", item.getName() + " added to cart");
    }
    
    private void updateCartCount() {
        int count = cart.stream().mapToInt(CartItem::getQuantity).sum();
        cartCountLabel.setText("Cart (" + count + ")");
    }
    
    @FXML
    private void handleViewCart() {
        System.out.println("DEBUG: handleViewCart() called");
        if (cart.isEmpty()) {
            showAlert("Cart Empty", "Please add items to cart");
            return;
        }
        SceneSwitcher.switchScene("cart.fxml");
    }
    
    @FXML
    private void handleLogout() {
        cart.clear();
        LoginController.currentUser = null;
        SceneSwitcher.switchScene("login.fxml");
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}