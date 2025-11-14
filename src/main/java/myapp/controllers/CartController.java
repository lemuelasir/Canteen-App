package myapp.controllers;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import myapp.models.CartItem;
import myapp.utils.SceneSwitcher;

public class CartController {
    
    @FXML
    private VBox cartContainer;
    
    @FXML
    private Label totalLabel;
    
    @FXML
    public void initialize() {
        loadCartItems();
        updateTotal();
    }
    
    private void loadCartItems() {
        for (CartItem item : MenuController.cart) {
            HBox itemBox = createCartItemBox(item);
            cartContainer.getChildren().add(itemBox);
        }
    }
    
    private HBox createCartItemBox(CartItem cartItem) {
        HBox box = new HBox(20);
        box.setPadding(new Insets(10));
        box.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e0e0e0; -fx-border-radius: 5; -fx-background-radius: 5;");
        
        Label nameLabel = new Label(cartItem.getMenuItem().getName());
        nameLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        nameLabel.setPrefWidth(200);
        
        Label quantityLabel = new Label("Qty: " + cartItem.getQuantity());
        quantityLabel.setPrefWidth(80);
        
        Label priceLabel = new Label("₹" + String.format("%.2f", cartItem.getTotalPrice()));
        priceLabel.setPrefWidth(100);
        
        Button removeButton = new Button("Remove");
        removeButton.setOnAction(e -> {
            MenuController.cart.remove(cartItem);
            cartContainer.getChildren().remove(box);
            updateTotal();
        });
        
        box.getChildren().addAll(nameLabel, quantityLabel, priceLabel, removeButton);
        return box;
    }
    
    private void updateTotal() {
        double total = MenuController.cart.stream()
            .mapToDouble(CartItem::getTotalPrice)
            .sum();
        totalLabel.setText("Total: ₹" + String.format("%.2f", total));
    }
    
    @FXML
    private void handleBackToMenu() {
        SceneSwitcher.switchScene("menu.fxml");
    }
    
    @FXML
    private void handleProceedToPayment() {
        SceneSwitcher.switchScene("payment.fxml");
    }
}