package utils;

import corepackage.MyImage;

/**
 * Classe utilitaire pour redimensionner les images.
 */
public class ImageResizer {

    /**
     * Redimensionne une image à la taille spécifiée.
     */
    public static MyImage resize(MyImage original, int newWidth, int newHeight) {
        int[][] resizedPixelData = new int[newHeight][newWidth];
        
        double xRatio = (double) original.getWidth() / newWidth;
        double yRatio = (double) original.getHeight() / newHeight;
        
        for (int y = 0; y < newHeight; y++) {
            for (int x = 0; x < newWidth; x++) {
                int srcX = (int) (x * xRatio);
                int srcY = (int) (y * yRatio);
                
                srcX = Math.min(srcX, original.getWidth() - 1);
                srcY = Math.min(srcY, original.getHeight() - 1);
                
                resizedPixelData[y][x] = original.getPixel(srcX, srcY);
            }
        }
        
        return new MyImage(newWidth, newHeight, resizedPixelData);
    }

    /**
     * Redimensionne deux images à la même taille.
     */
    public static MyImage[] resizeToSameSize(MyImage img1, MyImage img2) {
        int targetWidth = Math.min(img1.getWidth(), img2.getWidth());
        int targetHeight = Math.min(img1.getHeight(), img2.getHeight());
        
        MyImage resized1 = resize(img1, targetWidth, targetHeight);
        MyImage resized2 = resize(img2, targetWidth, targetHeight);
        
        return new MyImage[]{resized1, resized2};
    }
}