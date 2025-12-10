package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import utils.SceneManager;

public class WelcomeController {

    @FXML
    private Button startButton;

    @FXML
    private void handleStartButton() {
        try {
            Stage stage = (Stage) startButton.getScene().getWindow();
            SceneManager.switchScene(stage, SceneManager.SceneType.COMPARISON);
        } catch (Exception e) {
            System.err.println("❌ Erreur lors du changement de scène :");
            e.printStackTrace();
            showError("Impossible de charger la vue de comparaison", e.getMessage());
        }
    }

    private void showError(String header, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }
}