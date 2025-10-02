import java.util.ArrayList;

public class ListeApp {

    public static void main(String[] args) {
        // Creation des Liste
        ArrayList<Integer> Liste_Integer = new ArrayList<>();
        ArrayList<Float> Liste_Float = new ArrayList<>();
        ArrayList<Number> Liste_Number = new ArrayList<>();

        // 1. Ajout des elements dans les listes à l'aide de la méthode add
        Liste_Float.add(1/3f);
        Liste_Integer.add(2005);
        Liste_Number.add(3.14);
        Liste_Number.add(3L); 


        /* Quelles listes peuvent recevoir des Integer ? 
         *      Les Liste qui peuvent recevoir des Intergers sont:
         *          -Liste Interger 
         *          -Liste_Number
         * 
         *  Quelles listes peuvent recevoir des Float ?
         *      Les liste qui peuvent recevoir des float sont:
         *          -Liste_Float 
         *          -Liste_Number
         * Quelles listes peuvent recevoir des Long ? 
         *      Les liste qui peuvent recevoir des Long sont:
         *          -Liste_Number
         * 
         * NB: Number est une classe abstraite qui se trouve dans le package java.lang.
         *      Ça veut dire qu’on ne peut pas créer directement d’objet de type Number, 
         *      mais c’est une super-classe dont héritent toutes les classes numériques 
         *      comme Integer,Double,Float,Long,Short,Byte (et même 
         *      BigDecimal, BigInteger indirectement en passant par d’autres classes)
         *      Elle fournit des méthodes comme intValue(), doubleValue(), ou longValue()
         *      pour convertir un nombre dans différents types primitifs. Grâce à l’autoboxing,
         *      Java permet de transformer automatiquement un type primitif (par exemple int) en
         *      son équivalent objet (Integer) lorsqu’on l’ajoute dans une liste ou qu’on 
         *      l’associe à une variable de type Number. Cela permet de manipuler des collections
         *      génériques de nombres avec flexibilité : une List<Integer> n’accepte que des Integer,
         *      tandis qu’une List<Number> peut recevoir des Integer, des Float, ou encore des Long, 
         *      car ils héritent tous de Number.
        */


        //2 . methode addAll pour ransvaser une liste dans une autre.
        // Liste_Integer.addAll(Liste_Number); ne marche pas car les Interger herite de number Limite superieur et liste_number n'est pas frcement un integer
        Liste_Number.addAll(Liste_Number); // ceci marche car Liste_interger est une Collection<Integer> et Integer extends Number
        Liste_Integer.addAll(Liste_Integer); //ça marhce les deux sont Integer
        // Liste_Float.addAll(Liste_Number); premeir cas
        //Liste_Float.addAll(Liste_Integer); impossible car il ne sont pas hériter entre eux

    }
}