import java.util.Arrays;



public class ArraysVSboucle {
    /* a. Écrivez un programme qui affiche à la console tous les arguments 
    * de sa ligne de commande. Plutôt qu'une boucle, 
    * utilisez pour cela une des méthodes toString de la classe Arrays. 
    */
    public static void a(Stinrg[] a){
        System.out.println(Arrays.toString(a));
    }

    /*
    * Affichez seulement les cinq premiers arguments de la ligne de commande ; 
    * appuyez-vous sur une des méthodes copyOf de la classe Arrays
    */
    public static void b(Stinrg[] a){
        
    }
    public static void main(String[] args) {
        
        a(args);
        
    }
}
