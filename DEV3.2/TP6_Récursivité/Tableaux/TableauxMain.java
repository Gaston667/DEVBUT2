public class TableauxMain {

    public static int[] verstableauRecusif(String args[], int index){
        // cas de base 
        if (index == args.length) {
            return new int[args.length];
        }

        int tab[] = verstableauRecusif(args, index+1);
        tab[index] = Integer.parseInt(args[index]);

        return tab;
    }

    public static int compterPairsRecursif(int args[], int index){
        // cas de base 
        if (args.length == index) {
            return 0;
        }
        int compteur = (args[index] % 2 == 0) ? 1 : 0;
        return compteur + compterPairsRecursif(args, index+1);
    }

    public static int maximumRecursif(int args[], int index, int max){
        // cas de base 
        if (args.length == index) {
            return max;
        }

        int nouveauMax = Math.max(max, args[index]);
        return maximumRecursif(args, index+1, nouveauMax);
    }

    public static void affichageInverseRec(int args[], int index){
        // cas de base
        if (index < 0) {
            return;
        }
        // cas recursif
        System.out.println(args[index]);
        affichageInverseRec(args, index-1);

    }

    public static void main(String[] args){
        // Je verifie qu'il ya des arguemnts 
        if (args.length ==  0) {
            System.err.println("Le programe a besoin d'une suite d'entier relatif");
            return;
        }

        //  Transformation du string en int tab[]
        int Array[] = verstableauRecusif(args, 0);

        int nbpair = compterPairsRecursif(Array, 0);
        System.out.println("Le nombre de paire = "+nbpair);

        int max = maximumRecursif(Array, 0, Integer.MIN_VALUE);
        System.out.println("Maximum = "+max);

        // affichage inverse
        affichageInverseRec(Array, Array.length-1);


    }
}
