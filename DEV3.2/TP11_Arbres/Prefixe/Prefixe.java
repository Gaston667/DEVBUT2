import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class Prefixe {
    public static void main(String[] args) {
        // Je verifie qu'il y'a au moins 1 arguemnt
        if (args.length == 0) {
            System.err.println("Utilisation : java Arithmetique <expression postfixe>");
            System.err.println("Exemple : java Arithmetique 18 6 12 9 + + / 8 * 7 -");
            return;
        }

        // je construit mon
        Arbre arbre =new Arbre();
        arbre.construireDepuisPostfixe(args);

        System.out.println(arbre.versPrefixe());

    }
}
