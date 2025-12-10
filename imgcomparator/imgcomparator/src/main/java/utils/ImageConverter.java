package utils;

import corepackage.MyImage;

/**
 * Fournit des utilitaires pour la conversion d'images, notamment en niveaux de gris.
 */
public class ImageConverter {

    /**
     * Convertit une image couleur (MyImage) en une nouvelle image MyImage en niveaux de gris.
     * Chaque pixel de la nouvelle image sera en niveaux de gris, où les composantes R, G, B
     * sont égales à la valeur de gris calculée.
     * L'alpha est maintenu à 255 (opaque).
     *
     * @param original L'objet MyImage original.
     * @return Une nouvelle instance de MyImage représentant l'image en niveaux de gris.
     */
    public static MyImage convertToGrayscale(MyImage original) {
        int width = original.getWidth();
        int height = original.getHeight();
        int[][] grayPixelData = new int[height][width];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int grayValue = original.getGrayValue(x, y);
                // On encode la valeur de gris dans un format ARGB où R=G=B=grayValue
                // L'alpha est mis à 255 (opaque)
                grayPixelData[y][x] = (0xFF << 24) | (grayValue << 16) | (grayValue << 8) | grayValue;
            }
        }
        return new MyImage(width, height, grayPixelData);
    }
}