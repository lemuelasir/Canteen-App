package myapp.utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import myapp.Main;

public class SceneSwitcher {
    
    public static void switchScene(String fxmlFile) {
        try {
            Parent root = FXMLLoader.load(SceneSwitcher.class.getResource("/fxml/" + fxmlFile));
            Stage stage = Main.getPrimaryStage();
            Scene scene = new Scene(root);
            scene.getStylesheets().add(SceneSwitcher.class.getResource("/css/styles.css").toExternalForm());
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void switchSceneWithController(String fxmlFile, Object controller) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneSwitcher.class.getResource("/fxml/" + fxmlFile));
            loader.setController(controller);
            Parent root = loader.load();
            Stage stage = Main.getPrimaryStage();
            Scene scene = new Scene(root);
            scene.getStylesheets().add(SceneSwitcher.class.getResource("/css/styles.css").toExternalForm());
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}