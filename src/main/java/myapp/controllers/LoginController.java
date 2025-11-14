package myapp.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import myapp.database.UserDAO;
import myapp.models.User;
import myapp.utils.SceneSwitcher;

public class LoginController {
    
    @FXML
    private TextField usernameField;
    
    @FXML
    private PasswordField passwordField;
    
    private UserDAO userDAO = new UserDAO();
    public static User currentUser;
    
    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();
        
        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Error", "Please fill all fields");
            return;
        }
        
        User user = userDAO.loginUser(username, password);
        if (user != null) {
            currentUser = user;
            SceneSwitcher.switchScene("menu.fxml");
        } else {
            showAlert("Error", "Invalid credentials");
        }
    }
    
    @FXML
    private void handleGoToSignup() {
        SceneSwitcher.switchScene("signup.fxml");
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}