import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class prefixe {
    public static void main(String[] args) {
        // Je verifie qu'il y'a au moins 1 arguemnt
        if (args.length == 0) {
            System.out.println("Utilisation : java Arithmetique <expression postfixe>");
            System.out.println("Exemple : java Arithmetique 18 6 12 9 + + / 8 * 7 -");
            return;
        }

        // Je distingue les opérateurs des opérandes
        

        // Je creer ma pile 
        Deque<Node> Pile =new ArrayDeque<>();

        // Je cronstruit l'abre
        int operande;
        for (String token : args) {
            try {
                operande = Integer.parseInt(token);
                Node node =new Node(operande, null, null);
                Pile.push(node);
            } catch (NumberFormatException e) {
                
            }
        }

       
       


    }
}
