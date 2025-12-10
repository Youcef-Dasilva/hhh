package corepackage;

/**
 * Représente une image numérique en stockant ses dimensions et les données de ses pixels.
 * Les pixels sont stockés en format ARGB (Alpha, Rouge, Vert, Bleu) sous forme d'entiers.
 * Cette classe fournit des méthodes pour accéder aux dimensions de l'image,
 * ainsi qu'aux composantes de couleur individuelles (Alpha, Rouge, Vert, Bleu)
 * et à la valeur de gris d'un pixel donné.
 */
public class MyImage {

    private int width;  // Largeur de l'image en pixels
    private int height; // Hauteur de l'image en pixels
    /**
     * Tableau 2D stockant les données des pixels.
     * Chaque élément int représente un pixel en format ARGB.
     * La structure est [y][x] pour accéder aux pixels (ligne, colonne).
     */
    private int[][] pixelData;

    /**
     * Constructeur pour créer une nouvelle instance de MyImage.
     *
     * @param width     La largeur de l'image.
     * @param height    La hauteur de l'image.
     * @param pixelData Le tableau 2D des données de pixels (ARGB).
     */
    public MyImage(int width, int height, int[][] pixelData) {
        this.width = width;
        this.height = height;
        this.pixelData = pixelData;
    }

    /**
     * Retourne la largeur de l'image.
     *
     * @return La largeur de l'image en pixels.
     */
    public int getWidth() {
        return width;
    }

    /**
     * Retourne la hauteur de l'image.
     *
     * @return La hauteur de l'image en pixels.
     */
    public int getHeight() {
        return height;
    }

    /**
     * Retourne la valeur ARGB complète d'un pixel à des coordonnées données.
     *
     * @param x La coordonnée X (colonne) du pixel.
     * @param y La coordonnée Y (ligne) du pixel.
     * @return La valeur ARGB du pixel sous forme d'entier.
     * @throws IndexOutOfBoundsException si les coordonnées sont hors des limites de l'image.
     */
    public int getPixel(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            throw new IndexOutOfBoundsException("Coordonnées de pixel hors limites : (" + x + ", " + y + ")");
        }
        return pixelData[y][x];
    }

    /**
     * Retourne la composante Alpha (transparence) d'un pixel donné.
     *
     * @param x La coordonnée X (colonne) du pixel.
     * @param y La coordonnée Y (ligne) du pixel.
     * @return La valeur Alpha du pixel (0-255).
     */
    public int getAlpha(int x, int y) {
        int rgb = getPixel(x, y);
        return (rgb >> 24) & 0xFF;
    }

    /**
     * Retourne la composante Rouge d'un pixel donné.
     *
     * @param x La coordonnée X (colonne) du pixel.
     * @param y La coordonnée Y (ligne) du pixel.
     * @return La valeur Rouge du pixel (0-255).
     */
    public int getRed(int x, int y) {
        int rgb = getPixel(x, y);
        return (rgb >> 16) & 0xFF;
    }

    /**
     * Retourne la composante Verte d'un pixel donné.
     *
     * @param x La coordonnée X (colonne) du pixel.
     * @param y La coordonnée Y (ligne) du pixel.
     * @return La valeur Verte du pixel (0-255).
     */
    public int getGreen(int x, int y) {
        int rgb = getPixel(x, y);
        return (rgb >> 8) & 0xFF;
    }

    /**
     * Retourne la composante Bleue d'un pixel donné.
     *
     * @param x La coordonnée X (colonne) du pixel.
     * @param y La coordonnée Y (ligne) du pixel.
     * @return La valeur Bleue du pixel (0-255).
     */
    public int getBlue(int x, int y) {
        int rgb = getPixel(x, y);
        return rgb & 0xFF;
    }

    /**
     * Calcule et retourne la valeur en niveaux de gris d'un pixel donné.
     * La conversion utilise la formule de luminance standard :
     * Gray = 0.299 * Red + 0.587 * Green + 0.114 * Blue.
     *
     * @param x La coordonnée X (colonne) du pixel.
     * @param y La coordonnée Y (ligne) du pixel.
     * @return La valeur en niveaux de gris du pixel (0-255).
     */
    public int getGrayValue(int x, int y) {
        int r = getRed(x, y);
        int g = getGreen(x, y);
        int b = getBlue(x, y);
        return (int) (0.299 * r + 0.587 * g + 0.114 * b);
    }
}