package myapp.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import myapp.database.OrderDAO;
import myapp.models.CartItem;
import myapp.models.Order;
import myapp.utils.SceneSwitcher;

public class PaymentController {
    
    @FXML
    private Label totalLabel;
    
    private OrderDAO orderDAO = new OrderDAO();
    
    @FXML
    public void initialize() {
        double total = MenuController.cart.stream()
            .mapToDouble(CartItem::getTotalPrice)
            .sum();
        totalLabel.setText("Total Amount: ₹" + String.format("%.2f", total));
    }
    
    @FXML
    private void handlePayNow() {
        double total = MenuController.cart.stream()
            .mapToDouble(CartItem::getTotalPrice)
            .sum();
        
        StringBuilder itemsJson = new StringBuilder("[");
        for (int i = 0; i < MenuController.cart.size(); i++) {
            CartItem item = MenuController.cart.get(i);
            itemsJson.append("{\"name\":\"").append(item.getMenuItem().getName())
                    .append("\",\"quantity\":").append(item.getQuantity())
                    .append(",\"price\":").append(item.getMenuItem().getPrice())
                    .append("}");
            if (i < MenuController.cart.size() - 1) {
                itemsJson.append(",");
            }
        }
        itemsJson.append("]");
        
        Order order = new Order(LoginController.currentUser.getId(), itemsJson.toString(), total);
        if (orderDAO.createOrder(order)) {
            MenuController.cart.clear();
            SceneSwitcher.switchScene("success.fxml");
        }
    }
    
    @FXML
    private void handleBackToCart() {
        SceneSwitcher.switchScene("cart.fxml");
    }
}