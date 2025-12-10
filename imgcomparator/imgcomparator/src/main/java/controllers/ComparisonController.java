package controllers;

import algorithms.HistogramComparator;
import algorithms.PixelBasedComparator;
import corepackage.ImageLoader;
import corepackage.MyImage;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.FileChooser;
import javafx.scene.control.Button;
import utils.ImageUtils;

import java.io.File;
import java.io.FileInputStream;
import javafx.scene.control.ScrollPane;

/**
 * ComparisonController modifié : la popup d'image de différence affiche uniquement
 * l'image dans une fenêtre dont la taille s'adapte à l'image (avec scroll si trop grande).
 */
public class ComparisonController {

    @FXML private ImageView imageView1;
    @FXML private ImageView imageView2;
    @FXML private ImageView imageViewDiff;      // preview
    @FXML private Label placeholder1;
    @FXML private Label placeholder2;
    @FXML private Label image1DimLabel;
    @FXML private Label image2DimLabel;
    @FXML private Button loadButton1;
    @FXML private Button loadButton2;
    @FXML private Button compareButton;
    @FXML private Button showDiffButton;        // nouveau bouton
    @FXML private Label statusLabel;
    @FXML private ProgressIndicator progressIndicator;

    private MyImage myImage1;
    private MyImage myImage2;
    private Image fxImage1;
    private Image fxImage2;
    private Image lastDiffImage; // cache de la dernière diff générée

    @FXML
    private void initialize() {
        compareButton.setDisable(true);
        if (showDiffButton != null) showDiffButton.setDisable(true); // désactivé tant qu'aucune diff disponible
        progressIndicator.setVisible(false);
        if (image1DimLabel != null) image1DimLabel.setText("");
        if (image2DimLabel != null) image2DimLabel.setText("");
    }

    @FXML
    private void handleLoadImage1() { loadImage(1); }

    @FXML
    private void handleLoadImage2() { loadImage(2); }

    private void loadImage(int imageNumber) {
        javafx.stage.FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Sélectionner une image");
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg", "*.gif", "*.bmp")
        );

        Stage stage = (Stage) compareButton.getScene().getWindow();
        File file = fileChooser.showOpenDialog(stage);

        if (file != null) {
            try {
                Image fxImage = new Image(new FileInputStream(file));
                MyImage myImage = ImageLoader.loadImage(file.getAbsolutePath());

                if (imageNumber == 1) {
                    fxImage1 = fxImage;
                    myImage1 = myImage;
                    imageView1.setImage(fxImage1);
                    placeholder1.setVisible(false);
                    if (image1DimLabel != null) image1DimLabel.setText((int)fxImage1.getWidth() + " × " + (int)fxImage1.getHeight() + " px");
                } else {
                    fxImage2 = fxImage;
                    myImage2 = myImage;
                    imageView2.setImage(fxImage2);
                    placeholder2.setVisible(false);
                    if (image2DimLabel != null) image2DimLabel.setText((int)fxImage2.getWidth() + " × " + (int)fxImage2.getHeight() + " px");
                }

                // Si les deux images sont chargées -> activer comparaison et générer preview diff
                if (fxImage1 != null && fxImage2 != null) {
                    compareButton.setDisable(false);
                    try {
                        lastDiffImage = ImageUtils.createDifferenceImage(fxImage1, fxImage2);
                        if (lastDiffImage != null && imageViewDiff != null) imageViewDiff.setImage(lastDiffImage);
                        if (showDiffButton != null) showDiffButton.setDisable(lastDiffImage == null);
                    } catch (Exception e) {
                        System.err.println("Impossible de créer la diffImage (preview): " + e.getMessage());
                        lastDiffImage = null;
                        if (showDiffButton != null) showDiffButton.setDisable(true);
                    }
                }

            } catch (Exception e) {
                showError("Erreur lors du chargement : " + e.getMessage());
            }
        }
    }

    /**
     * Calculer les métriques (histogramme + MAD), afficher le popup texte.
     * La génération de l'image de différence met à jour lastDiffImage (cache)
     * et active le bouton "Image de différence".
     */
    @FXML
    private void handleCompare() {
        if (myImage1 == null || myImage2 == null) {
            showError("Veuillez charger les deux images.");
            return;
        }

        progressIndicator.setVisible(true);
        statusLabel.setText("Comparaison en cours...");
        compareButton.setDisable(true);

        new Thread(() -> {
            try {
                boolean needsResizing = (myImage1.getWidth() != myImage2.getWidth() ||
                                        myImage1.getHeight() != myImage2.getHeight());

                if (needsResizing) {
                    Platform.runLater(() -> statusLabel.setText("⚙️ Redimensionnement en cours..."));
                    Thread.sleep(300);
                }

                HistogramComparator histogramComp = new HistogramComparator();
                PixelBasedComparator pixelComp = new PixelBasedComparator();

                String histogramResult = histogramComp.compareWithInterpretation(myImage1, myImage2);
                double pixelResult = pixelComp.compare(myImage1, myImage2);

                // Générer la diffImage (potentiellement lourde)
                Image diffImage = null;
                try {
                    diffImage = ImageUtils.createDifferenceImage(fxImage1, fxImage2);
                } catch (Exception e) {
                    System.err.println("Erreur lors de la génération de l'image de différence: " + e.getMessage());
                }
                lastDiffImage = diffImage; // met à jour le cache (peut être null)

                Image finalDiff = lastDiffImage;
                Platform.runLater(() -> {
                    progressIndicator.setVisible(false);
                    statusLabel.setText("✓ Comparaison terminée !");
                    compareButton.setDisable(false);

                    // Affiche popup texte (histogramme + MAD)
                    showResultsAlert(histogramResult, pixelResult, needsResizing);

                    // active/désactive le bouton showDiff selon disponibilité
                    if (showDiffButton != null) showDiffButton.setDisable(finalDiff == null);
                });

            } catch (Exception e) {
                Platform.runLater(() -> {
                    progressIndicator.setVisible(false);
                    statusLabel.setText("");
                    compareButton.setDisable(false);
                    showError("Erreur : " + e.getMessage());
                });
            }
        }).start();
    }

    /**
     * Handler du bouton "Image de différence" : affiche la popup image de différence.
     * Tente de regénérer la diff si besoin.
     */
    @FXML
    private void handleShowDiff() {
        if (lastDiffImage == null) {
            if (fxImage1 != null && fxImage2 != null) {
                try {
                    lastDiffImage = ImageUtils.createDifferenceImage(fxImage1, fxImage2);
                } catch (Exception e) {
                    showError("Impossible de générer l'image de différence : " + e.getMessage());
                    return;
                }
            } else {
                showError("Aucune image de différence disponible. Chargez les deux images puis calculez la différence.");
                return;
            }
        }

        if (lastDiffImage != null) {
            showDiffWindow(lastDiffImage);
        } else {
            showError("Aucune image de différence disponible.");
        }
    }

    /**
     * Ouvre une nouvelle fenêtre qui affiche uniquement l'image de différence.
     * La fenêtre prend la taille exacte de l'image (si possible). Si l'image dépasse
     * la taille d'écran disponible, on ajuste l'affichage et on active le ScrollPane.
     */
    private void showDiffWindow(Image diffImage) {
        try {
            Stage owner = (Stage) compareButton.getScene().getWindow();

            // Dimensions image
            double imgW = diffImage.getWidth();
            double imgH = diffImage.getHeight();

            // Espace écran disponible
            Rectangle2D screen = Screen.getPrimary().getVisualBounds();
            double maxW = screen.getWidth() - 100; // marge
            double maxH = screen.getHeight() - 100;

            ImageView view = new ImageView(diffImage);
            view.setPreserveRatio(true);

            Scene scene;
            if (imgW <= maxW && imgH <= maxH) {
                // Fenêtre de la taille exacte de l'image
                view.setFitWidth(imgW);
                view.setFitHeight(imgH);
                StackPane root = new StackPane(view);
                root.setStyle("-fx-background-color: white;");
                scene = new Scene(root, imgW, imgH);
            } else {
                // Image trop grande -> afficher avec ScrollPane et adapter la fenêtre
                double fitW = Math.min(imgW, maxW);
                double fitH = Math.min(imgH, maxH);
                view.setFitWidth(fitW);
                view.setFitHeight(fitH);
                ScrollPane scroll = new ScrollPane(view);
                scroll.setFitToWidth(true);
                scroll.setFitToHeight(true);
                scroll.setPannable(true);
                VBox root = new VBox(scroll);
                VBox.setVgrow(scroll, Priority.ALWAYS);
                root.setStyle("-fx-background-color: white;");
                scene = new Scene(root, fitW, fitH);
            }

            Stage dialog = new Stage();
            dialog.initOwner(owner);
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.initStyle(StageStyle.DECORATED); // garde la barre de fenêtre (fermeture via X)
            dialog.setTitle("Image de différence");
            dialog.setScene(scene);

            // Affiche la fenêtre (non bloquante) — utilisateur ferme via la croix de la fenêtre
            dialog.show();

        } catch (Exception ex) {
            ex.printStackTrace();
            showError("Impossible d'afficher l'image de différence : " + ex.getMessage());
        }
    }

    /**
     * Affiche l'Alert texte avec les résultats (histogramme + MAD)
     */
    private void showResultsAlert(String histogramResult, double pixelResult, boolean wasResized) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Résultats de la Comparaison");
        alert.setHeaderText("📊 Analyse des Images");

        StringBuilder content = new StringBuilder();
        if (wasResized) {
            content.append("⚙ Les images ont été redimensionnées\n\n");
        }
        content.append("🔵 Histogramme : ").append(histogramResult).append("\n\n");
        content.append(String.format("🔴 Pixels (MAD) : %.2f%%", pixelResult));

        alert.setContentText(content.toString());
        alert.initOwner(compareButton.getScene().getWindow());
        alert.showAndWait();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText("Une erreur est survenue");
        alert.setContentText(message);
        if (compareButton != null && compareButton.getScene() != null) {
            alert.initOwner(compareButton.getScene().getWindow());
        }
        alert.showAndWait();
    }
}