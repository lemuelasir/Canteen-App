package myapp.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import myapp.database.UserDAO;
import myapp.utils.SceneSwitcher;

public class SignupController {
    
    @FXML
    private TextField usernameField;
    
    @FXML
    private PasswordField passwordField;
    
    @FXML
    private PasswordField confirmPasswordField;
    
    private UserDAO userDAO = new UserDAO();
    
    @FXML
    private void handleSignup() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();
        String confirmPassword = confirmPasswordField.getText().trim();
        
        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            showAlert("Error", "Please fill all fields");
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            showAlert("Error", "Passwords do not match");
            return;
        }
        
        if (userDAO.registerUser(username, password)) {
            showAlert("Success", "Registration successful! Please login.");
            SceneSwitcher.switchScene("login.fxml");
        } else {
            showAlert("Error", "Username already exists");
        }
    }
    
    @FXML
    private void handleGoToLogin() {
        SceneSwitcher.switchScene("login.fxml");
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}