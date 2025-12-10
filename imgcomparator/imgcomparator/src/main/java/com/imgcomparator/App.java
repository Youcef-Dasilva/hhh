package com.imgcomparator;

import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import utils.SceneManager;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        try {
            SceneManager.switchScene(stage, SceneManager.SceneType.WELCOME);
            
             try {
                Image icon = new Image(getClass().getResourceAsStream("/com/aldrin/imgcomparator/comparaison.png"));
                if (icon != null) stage.getIcons().add(icon);
            } catch (Exception e) {
                System.out.println("Icon non trouvée ou impossible à charger.");
            }    
            stage.show();
        } catch (Exception e) {
            System.err.println("❌ Erreur au démarrage de l'application :");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}