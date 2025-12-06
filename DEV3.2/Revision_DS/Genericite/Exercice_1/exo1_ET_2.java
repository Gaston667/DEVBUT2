public class exo1_ET_2 {

    /*
        Exercice 1 – Méthode générique simple
        Écris une méthode afficherTableau qui affiche tous les éléments d’un tableau, quel que soit leur type.
    */

    public static <T> void  afficherTableau( T[] tab){
        for (T t : tab) {
            System.out.println(t);
        }
    }

    /*
        Exercice 2 – Méthode générique avec valeur de retour

        Écris une méthode getElement qui renvoie le 3e élément d’un tableau, quel que soit son type.
        Si le tableau contient moins de 3 éléments, renvoie null.
    */

    public static <T> T getElement(T[] tab) {
        if (tab.length < 3) {
            return  null;
        }else{
            return tab[2];
        }
    }

    public static void main(String[] args) {
        // Exo 1
        Integer[] nombres = {1, 2, 3};
        String[] mots = {"Bonjour", "Salut", "Bye"};
        afficherTableau(nombres);
        afficherTableau(mots);

        // Exo2
        String[] noms = {"Ali", "Moussa", "Nadia", "Seynabou"};
        System.out.println("\nExo2: \n"+getElement(noms)); // devrait afficher "Nadia"

        Integer[] valeurs = {10, 20};
        System.out.println(getElement(valeurs)); // devrait afficher "null"

    }
}
