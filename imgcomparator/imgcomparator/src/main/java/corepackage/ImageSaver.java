package corepackage;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * Utilitaires pour la sauvegarde d'objets MyImage vers des fichiers image.
 * Utile pour visualiser les résultats de transformations ou pour le débogage.
 */
public class ImageSaver {

    /**
     * Sauvegarde un objet MyImage dans un fichier au chemin spécifié.
     *
     * @param image       L'objet MyImage à sauvegarder.
     * @param filePath    Le chemin complet du fichier de destination.
     * @param formatName  Le format de l'image à sauvegarder (ex: "png", "jpg", "bmp").
     * @throws IOException Si une erreur d'écriture se produit.
     */
    public static void saveImage(MyImage image, String filePath, String formatName) throws IOException {
        // Créer un BufferedImage à partir de notre MyImage
        BufferedImage bufferedImage = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_ARGB);

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                bufferedImage.setRGB(x, y, image.getPixel(x, y));
            }
        }

        // Écrire le BufferedImage dans le fichier
        File outputfile = new File(filePath);
        ImageIO.write(bufferedImage, formatName, outputfile);
        System.out.println("Image sauvegardée : " + filePath);
    }
}
