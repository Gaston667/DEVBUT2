public class Factoriel{
    public static int factoriel(int n, int depth){
        String indent = " ".repeat(depth);
        System.out.println(indent+"Appel de factoriel(" + n + ")");
        // cas de base 
        if(n == 0){
            System.out.println(indent+"Retour de factoriel(" + n + ") = "+ 1 +" (C'est le cas de base)");
            return 1;
        }

        // cas recursif
        int resultat = n * factoriel(n-1, depth+2);
        System.out.println(indent+"Retour de factoriel(" + n + ") = "+ resultat);
        return resultat;
    }

    public static void main(String[] args) {
        int n = 4;
        System.out.println(n+"! = "+ factoriel(n,2));
    }
}