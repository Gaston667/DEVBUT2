import java.util.ArrayList;
import java.util.List;

public class Main_pecs {
    /*
        Exercice 6 – Types bornés (extends et super)
        Crée une méthode afficherListe qui prend une List<? extends Number> et affiche ses éléments.
        Crée une méthode ajouterEntier qui prend une List<? super Integer> et ajoute un entier à la liste.
    */

    // je veux une liste de n’importe quel sous-type de Number (donc Integer, Double, etc.). 
    public static void afficherListe(List<? extends Number> parametre){
        for (Number p : parametre) {
            System.out.println(p);
        }
    }


    /* Je veux une liste d’Integer, ou de quelque chose de plus général (comme Number ou Object). */
    public static void ajouterEntier(List<? super Integer> list, Integer x){
       list.add(x);
    }

    public static void main(String[] args) {
        List<Integer> li = new ArrayList<>();
        List<Number> ln = new ArrayList<>();

        ajouterEntier(li, 5);
        ajouterEntier(ln, 10);

        afficherListe(li);
        afficherListe(ln);

    }
}
