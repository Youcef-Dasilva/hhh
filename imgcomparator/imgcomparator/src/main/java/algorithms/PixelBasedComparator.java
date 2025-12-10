package algorithms;

import corepackage.MyImage;
import utils.ImageConverter;
import utils.ImageResizer;

public class PixelBasedComparator implements ImageComparator {

    @Override
    public double compare(MyImage img1, MyImage img2) {
        // Si les images n'ont pas les mêmes dimensions, les redimensionner
        if (img1.getWidth() != img2.getWidth() || img1.getHeight() != img2.getHeight()) {
            MyImage[] resizedImages = ImageResizer.resizeToSameSize(img1, img2);
            img1 = resizedImages[0];
            img2 = resizedImages[1];
        }

        MyImage grayImg1 = ImageConverter.convertToGrayscale(img1);
        MyImage grayImg2 = ImageConverter.convertToGrayscale(img2);

        long totalDifference = 0;
        int width = img1.getWidth();
        int height = img1.getHeight();
        int maxPixelValue = 255;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int grayValue1 = grayImg1.getGrayValue(x, y);
                int grayValue2 = grayImg2.getGrayValue(x, y);
                totalDifference += Math.abs(grayValue1 - grayValue2);
            }
        }

        double maxPossibleDifference = (double) width * height * maxPixelValue;
        
        if (maxPossibleDifference == 0) {
             return (totalDifference == 0) ? 0.0 : 100.0;
        }

        return (totalDifference / maxPossibleDifference) * 100.0;
    }

    @Override
    public String getName() {
        return "Comparateur basé sur la Différence Absolue Moyenne (MAD) en niveaux de gris";
    }
}