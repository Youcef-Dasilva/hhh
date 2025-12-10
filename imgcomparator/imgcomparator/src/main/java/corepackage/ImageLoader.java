package corepackage;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * Utilitaires pour le chargement d'images depuis le système de fichiers.
 * Utilise la bibliothèque standard Java `javax.imageio` pour lire divers formats d'images
 * (JPG, PNG, BMP, GIF) et les convertir en objets `MyImage`.
 */
public class ImageLoader {

    /**
     * Charge une image depuis le chemin spécifié et la convertit en un objet MyImage.
     *
     * @param filePath Le chemin complet du fichier image.
     * @return Un objet MyImage contenant les données de l'image.
     * @throws IOException Si une erreur de lecture/décompression se produit ou si le fichier est introuvable.
     */
    public static MyImage loadImage(String filePath) throws IOException {
        File file = new File(filePath);
        BufferedImage bufferedImage = ImageIO.read(file);

        if (bufferedImage == null) {
            throw new IOException("Impossible de lire l'image. Le format pourrait être non supporté ou le fichier est corrompu : " + filePath);
        }

        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        int[][] pixelData = new int[height][width]; // [y][x]

        // Remplir le tableau pixelData avec les valeurs ARGB de BufferedImage
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                pixelData[y][x] = bufferedImage.getRGB(x, y);
            }
        }

        return new MyImage(width, height, pixelData);
    }
}
