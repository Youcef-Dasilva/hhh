package utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class SceneManager {

    public enum SceneType {
        WELCOME("/com/aldrin/imgcomparator/welcome.fxml", "ImgComparator - Accueil", 800, 600),
        COMPARISON("/com/aldrin/imgcomparator/comparaison.fxml", "ImgComparator - Comparaison", 1000, 700);

        private final String fxmlPath;
        private final String title;
        private final int width;
        private final int height;

        SceneType(String fxmlPath, String title, int width, int height) {
            this.fxmlPath = fxmlPath;
            this.title = title;
            this.width = width;
            this.height = height;
        }

        public String getFxmlPath() {
            return fxmlPath;
        }

        public String getTitle() {
            return title;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }
    }

    public static void switchScene(Stage stage, SceneType sceneType) throws IOException {
        URL fxmlUrl = SceneManager.class.getResource(sceneType.getFxmlPath());
        
        if (fxmlUrl == null) {
            throw new IOException("Fichier FXML introuvable : " + sceneType.getFxmlPath());
        }
        
        FXMLLoader loader = new FXMLLoader(fxmlUrl);
        Parent root = loader.load();
        
        Scene scene = new Scene(root, sceneType.getWidth(), sceneType.getHeight());
        
        // Ajouter le CSS
        try {
            URL cssUrl = SceneManager.class.getResource("/com/aldrin/imgcomparator/styles.css");
            if (cssUrl != null) {
                scene.getStylesheets().add(cssUrl.toExternalForm());
            }
        } catch (Exception e) {
            System.out.println("⚠️ CSS non chargé");
        }
        
        stage.setScene(scene);
        stage.setTitle(sceneType.getTitle());
    }
}