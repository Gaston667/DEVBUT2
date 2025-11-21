public class prefixe {
    public static void main(String[] args) {
        // Programtion defensifve
        if (args.length == 0) {
            System.out.println("Utilisation : java Arithmetique <expression postfixe>");
            System.out.println("Exemple : java Arithmetique 18 6 12 9 + + / 8 * 7 -");
            return;
        }

       // Je cree l'arbre
       ConstArbre arbre =new ConstArbre(args);


    }
}
