import java.util.Deque;
import java.util.ArrayDeque;

public class Arithmetique{

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage : java Arithmetique <expression postfixe>");
            System.out.println("Exemple : java Arithmetique 18 6 12 9 + + / 8 * 7 -");
            return;
        }

        // On use une pile base sur araydeque
        Deque<Double> pile =new ArrayDeque<>();
        
        for (String token : args) {
            if (Character.isDigit(token.charAt(0))) {
                // je verifie si c un nombre je l'empile
                pile.push(Double.parseDouble(token));
            }else{
                // si c un opperateur
                double b = pile.pop(); // operande 2
                double a = pile.pop(); // operande 1
                double resultat = 0;

                switch (token) {
                    case "+":
                        resultat = a + b;
                        break;
                    case "-":
                        resultat = a - b;
                        break;
                    case "*":
                        resultat = a * b;
                        break;
                    case "/":
                        resultat = a / b;
                        break;
                    default:
                        System.out.println("Erreur : opérateur inconnu " + token);
                        return;
                }

                // j'empile le resultat
                pile.push(resultat);
            }
        }
       
        // Le résultat final qui est en haut de la pile
        System.out.println("Résultat = " + pile.pop());
    }
}