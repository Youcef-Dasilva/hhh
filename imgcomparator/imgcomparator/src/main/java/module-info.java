module imgcomparator {
    // Modules JavaFX requis
    requires javafx.controls;
    requires javafx.fxml;
    
    // Module Java standard pour les images (BufferedImage, ImageIO)
    requires java.desktop;
    
    // Ouvrir les packages de contrôleurs à JavaFX pour l'injection FXML
    opens controllers to javafx.fxml;
    
    // Exporter le package principal pour JavaFX
    exports com.imgcomparator;
    
    // Exporter les contrôleurs
    exports controllers;
    
    // Optionnel : exporter les autres packages si nécessaire
    exports algorithms;
    exports corepackage;
    exports utils;
}