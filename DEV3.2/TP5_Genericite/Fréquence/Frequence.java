


/*
    On souhaite concevoir une méthode qui prend un tableau en argument et renvoie l'élément qui s'y répète le plus. 
    En cas d'égalité, l'élément d'indice le plus faible sera privilégié. 
    Cette méthode devra marcher pour des tableaux contenant tous types d'objet.

    La méthode de l'exercice précédent ne donne pas toutes les informations que l'on pourrait désirer. 
    Pour lui permettre de renvoyer à la fois l'élément le plus répété et sa fréquence (le nombre de répétition), 
    on va construire une classe Association contenant un élément (de type variable) et une fréquence (de type entier). 
    Il faudra prévoir des accesseurs pour chaque attribut, un constructeur et une surcharge de la méthode toString. 
    Dans un diagramme de classe, ça se représenterait ainsi :

*/
public class Frequence {
    public static<T> Listee<T> mostFrequent(T[] tab){
        if (tab == null || tab.length == 0) {
            return null;
        }

        // On initialise la liste avec le premier élément du tableau
        // On crée un premier maillon (Association)
        Association<T> bestElement = new Association<>(tab[0], 1); 
        // La liste chaînée commence donc par ce maillon
        Listee<T> res =new Listee<>(bestElement);


        // On parcourt le tableau pour ajouter chaque élément dans la liste
        for (T elem : tab) {
            //int count = 0;
            // Compte le nombre d'occurrences de array[i]
            // for (T tab1 : tab) {
            //     if (tab1.equals(elem)) {
            //         count++;
            //     }
            // }
            // Mise a jour du meilleure element
            // if (count > bestElement.getFrequence()) {
            //      bestElement.setFrequence(count);
            //      bestElement.setElement(elem);
            // }

            
            // Chaque appel à ajouter() :
            //  - incrémente la fréquence si l’élément existe déjà
            //  - ou crée un nouveau maillon sinon
            res.ajouter(elem);
        }

        // Une fois tous les éléments ajoutés,
        // on renvoie la liste complète contenant les fréquences
        return res;
    }

    public static void main(String[] args) {
        System.out.println(Frequence.mostFrequent(args));
    }
}

