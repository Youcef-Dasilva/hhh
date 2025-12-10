package utils;

import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;

/**
 * Image utilities en pur JavaFX (aucune dépendance à javafx.embed.swing).
 * - resize: redimensionnement en nearest-neighbor (rapide, portable)
 * - createDifferenceImage: redimensionne si nécessaire puis calcule la diff (rouge)
 */
public class ImageUtils {

    /**
     * Redimensionne une Image JavaFX à width x height en pur JavaFX (nearest-neighbor).
     * Qualité correcte et pas de dépendance Swing.
     */
    public static Image resize(Image src, int targetW, int targetH) {
        if (src == null || targetW <= 0 || targetH <= 0) return null;
        PixelReader reader = src.getPixelReader();
        if (reader == null) return null;

        int srcW = (int) Math.max(1, src.getWidth());
        int srcH = (int) Math.max(1, src.getHeight());

        WritableImage out = new WritableImage(targetW, targetH);
        PixelWriter writer = out.getPixelWriter();

        // Rapport d'échelle
        double xRatio = (double) srcW / targetW;
        double yRatio = (double) srcH / targetH;

        for (int y = 0; y < targetH; y++) {
            int srcY = Math.min(srcH - 1, (int) (y * yRatio));
            for (int x = 0; x < targetW; x++) {
                int srcX = Math.min(srcW - 1, (int) (x * xRatio));
                // nearest neighbor
                Color c = reader.getColor(srcX, srcY);
                writer.setColor(x, y, c);
            }
        }
        return out;
    }

    /**
     * Crée l'image de différence entre a et b.
     * Si les tailles diffèrent, on redimensionne les deux images à la zone commune (min width/min height)
     * en utilisant resize(...) ci-dessus afin d'avoir une correspondance pixel à pixel.
     */
    public static Image createDifferenceImage(Image a, Image b) {
        if (a == null || b == null) return null;

        // zone commune
        int w = (int) Math.min(a.getWidth(), b.getWidth());
        int h = (int) Math.min(a.getHeight(), b.getHeight());
        if (w <= 0 || h <= 0) return null;

        // redimensionner si nécessaire
        Image aa = ((int) a.getWidth() == w && (int) a.getHeight() == h) ? a : resize(a, w, h);
        Image bb = ((int) b.getWidth() == w && (int) b.getHeight() == h) ? b : resize(b, w, h);

        if (aa == null || bb == null) return null;

        PixelReader pa = aa.getPixelReader();
        PixelReader pb = bb.getPixelReader();
        if (pa == null || pb == null) return null;

        WritableImage diff = new WritableImage(w, h);
        PixelWriter writer = diff.getPixelWriter();

        final double threshold = 0.02; // seuil pour ignorer très petites différences (0..1)

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                Color ca = pa.getColor(x, y);
                Color cb = pb.getColor(x, y);

                double dr = Math.abs(ca.getRed() - cb.getRed());
                double dg = Math.abs(ca.getGreen() - cb.getGreen());
                double db = Math.abs(ca.getBlue() - cb.getBlue());

                double diffIntensity = (dr + dg + db) / 3.0; // 0..1

                if (diffIntensity <= threshold) {
                    // similaire -> transparent
                    writer.setColor(x, y, Color.color(0, 0, 0, 0));
                } else {
                    // mise en évidence en rouge (alpha proportionnel)
                    double alpha = Math.min(0.95, diffIntensity * 1.5);
                    writer.setColor(x, y, Color.color(1.0, 0.0, 0.0, alpha));
                }
            }
        }

        return diff;
    }
}