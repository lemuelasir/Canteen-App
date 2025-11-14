package myapp.controllers;

import javafx.fxml.FXML;
import myapp.utils.SceneSwitcher;

public class SuccessController {
    
    @FXML
    private void handleBackToMenu() {
        SceneSwitcher.switchScene("menu.fxml");
    }
    
    @FXML
    private void handleLogout() {
        LoginController.currentUser = null;
        SceneSwitcher.switchScene("login.fxml");
    }
}