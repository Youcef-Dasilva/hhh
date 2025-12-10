package algorithms;

import corepackage.MyImage;
import utils.ImageConverter;
import utils.ImageResizer;
import utils.MathUtils;

public class HistogramComparator implements ImageComparator {

    private int[] calculateGrayscaleHistogram(MyImage image) {
        int[] histogram = new int[256];

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int grayValue = image.getGrayValue(x, y);
                if (grayValue >= 0 && grayValue <= 255) {
                    histogram[grayValue]++;
                }
            }
        }
        return histogram;
    }

    @Override
    public double compare(MyImage img1, MyImage img2) {
        // Si les images n'ont pas les mêmes dimensions, les redimensionner
        if (img1.getWidth() != img2.getWidth() || img1.getHeight() != img2.getHeight()) {
            MyImage[] resizedImages = ImageResizer.resizeToSameSize(img1, img2);
            img1 = resizedImages[0];
            img2 = resizedImages[1];
        }

        // Convertir les images en niveaux de gris
        MyImage grayImg1 = ImageConverter.convertToGrayscale(img1);
        MyImage grayImg2 = ImageConverter.convertToGrayscale(img2);
        
        // Calculer les histogrammes
        int[] hist1 = calculateGrayscaleHistogram(grayImg1);
        int[] hist2 = calculateGrayscaleHistogram(grayImg2);

        return MathUtils.euclideanDistance(hist1, hist2);
    }

    /**
     * Interprète la distance euclidienne en une catégorie de similarité.
     */
    private String interpretDistance(double distance) {
        if (distance == 0) {
            return "Identiques";
        } else if (distance <= 2000) {
            return "Très similaires";
        } else if (distance <= 50000) {
            return "Différence moyenne";
        } else {
            return "Très différentes";
        }
    }

    /**
     * Compare deux images et retourne un résultat formaté avec interprétation.
     */
    public String compareWithInterpretation(MyImage img1, MyImage img2) {
        double distance = compare(img1, img2);
        String interpretation = interpretDistance(distance);
        return String.format("%.0f - %s", distance, interpretation);
    }

    @Override
    public String getName() {
        return "Comparateur basé sur la distance euclidienne des histogrammes en niveaux de gris";
    }
}