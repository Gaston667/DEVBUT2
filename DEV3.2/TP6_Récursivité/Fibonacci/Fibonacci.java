import java.util.HashMap;

public class Fibonacci {

    private static long startTime = 0;

    // --------------------------------------------------------
    // Chronomètre
    // --------------------------------------------------------
    public static double chrono(boolean start) {
        if (start) {
            startTime = System.nanoTime();
            return 0;
        } else {
            long fin = System.nanoTime();
            double dureeMs = (fin - startTime) / 1_000_000.0;
            return Math.round(dureeMs * 100000.0) / 100000.0;
        }
    }

    // --------------------------------------------------------
    // Fibonacci lent (récursif pur)
    // --------------------------------------------------------
    public static int fibonacciLent(int n, int depth){
        if(n == 0) return 0;
        if(n == 1) return 1;
        return fibonacciLent(n-1, depth+2) + fibonacciLent(n-2, depth+2);
    }

    // --------------------------------------------------------
    // Fibonacci rapide (mémoïsation)
    // --------------------------------------------------------
    private static HashMap<Integer, Integer> memo = new HashMap<>();

    public static int fibonacciRapide(int n){
        if (n <= 1) return n;

        if (memo.containsKey(n))
            return memo.get(n);

        int r = fibonacciRapide(n - 1) + fibonacciRapide(n - 2);
        memo.put(n, r);
        return r;
    }

    // --------------------------------------------------------
    // Affichage d’un graphique ASCII
    // --------------------------------------------------------
    public static void afficherGraphique(int[] valeursN, double[] tempsLent, double[] tempsRapide) {
        System.out.println("\n===== GRAPHIQUE ASCII DE L'ÉVOLUTION DES TEMPS (ms) =====\n");

        System.out.println("n   | Temps lent | Temps rapide ");
        System.out.println("-------------------------------------");

        for (int i = 0; i < valeursN.length; i++) {
            System.out.printf("%2d  | %10.5f | %10.5f   ", valeursN[i], tempsLent[i], tempsRapide[i]);

            // Barre pour comparer visuellement
            int barL = (int)(tempsLent[i] * 1.5);
            int barR = (int)(tempsRapide[i] * 30);

            System.out.print("   ");

            for (int j = 0; j < barL; j++) System.out.print("*");
            System.out.print(" | ");
            for (int j = 0; j < barR; j++) System.out.print("#");

            System.out.println();
        }
    }

    // --------------------------------------------------------
    // MAIN
    // --------------------------------------------------------
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Usage : java Fibonacci <n>");
            return;
        }

        int n = Integer.parseInt(args[0]);

        // ----------- Comparaison des deux approches -----------

        int[] values = new int[n+1];
        double[] tempsLent = new double[n+1];
        double[] tempsRapide = new double[n+1];

        for (int i = 0; i <= n; i++) {
            values[i] = i;

            // Méthode lente
            chrono(true);
            fibonacciLent(i, 0);
            tempsLent[i] = chrono(false);

            // Méthode rapide
            chrono(true);
            fibonacciRapide(i);
            tempsRapide[i] = chrono(false);
        }

        // ----------- Affichage des résultats -----------

        System.out.println("\n===== Résultat =====");
        System.out.println("Fibonacci lent ("+n+") = " + fibonacciLent(n, 0));
        System.out.println("Fibonacci rapide ("+n+") = " + fibonacciRapide(n));

        // ----------- Graphique ASCII -----------

        afficherGraphique(values, tempsLent, tempsRapide);
    }
}
