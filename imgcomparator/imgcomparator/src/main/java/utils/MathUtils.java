package utils;

/**
 * Fournit des fonctions mathématiques utilitaires pour les calculs de comparaison d'images.
 */
public class MathUtils {

    /**
     * Calcule la distance euclidienne entre deux vecteurs d'entiers.
     * La distance euclidienne est la racine carrée de la somme des carrés des différences
     * entre les éléments correspondants des vecteurs.
     *
     * @param vector1 Le premier vecteur.
     * @param vector2 Le second vecteur.
     * @return La distance euclidienne entre les deux vecteurs.
     * @throws IllegalArgumentException si les vecteurs n'ont pas la même taille.
     */
    public static double euclideanDistance(int[] vector1, int[] vector2) {
        if (vector1.length != vector2.length) {
            throw new IllegalArgumentException("Les vecteurs doivent avoir la même taille pour calculer la distance euclidienne.");
        }

        long sumOfSquares = 0;
        for (int i = 0; i < vector1.length; i++) {
            long diff = vector1[i] - vector2[i];
            sumOfSquares += diff * diff;
        }
        return Math.sqrt(sumOfSquares);
    }
    
    /**
     * Calcule la somme des différences absolues entre deux vecteurs d'entiers.
     * Utile pour la comparaison d'histogrammes par exemple.
     *
     * @param vector1 Le premier vecteur.
     * @param vector2 Le second vecteur.
     * @return La somme des différences absolues.
     * @throws IllegalArgumentException si les vecteurs n'ont pas la même taille.
     */
    public static long absoluteDifferenceSum(int[] vector1, int[] vector2) {
        if (vector1.length != vector2.length) {
            throw new IllegalArgumentException("Les vecteurs doivent avoir la même taille pour calculer la somme des différences absolues.");
        }
        long sum = 0;
        for (int i = 0; i < vector1.length; i++) {
            sum += Math.abs(vector1[i] - vector2[i]);
        }
        return sum;
    }
}
