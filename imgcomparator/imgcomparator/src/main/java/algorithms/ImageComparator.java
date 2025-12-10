package algorithms;

import corepackage.MyImage;

/**
 * Interface définissant le contrat pour tout algorithme de comparaison d'images.
 * Toute classe implémentant cette interface doit pouvoir comparer deux objets MyImage
 * et retourner un score de différence (ou de similarité), ainsi que son nom.
 */
public interface ImageComparator {

    /**
     * Compare deux images et retourne un score de différence.
     * Un score plus bas indique une plus grande similarité, un score plus élevé une plus grande différence.
     * La plage exacte et la signification du score dépendent de l'implémentation spécifique.
     *
     * @param img1 La première image à comparer.
     * @param img2 La seconde image à comparer.
     * @return Un score de différence (ex: pourcentage de différence, distance, etc.).
     * @throws IllegalArgumentException si les images ne peuvent pas être comparées (ex: tailles différentes).
     */
    
    double compare(MyImage img1, MyImage img2);

    /**
     * Retourne le nom de l'algorithme de comparaison.
     * Utile pour l'affichage des résultats dans l'interface utilisateur.
     *
     * @return Le nom de l'algorithme.
     */
    String getName();
}
