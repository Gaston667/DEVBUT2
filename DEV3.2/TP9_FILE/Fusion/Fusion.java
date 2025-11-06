import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;


/* 
    Pour comprendre les commentaires: 
        - token dans le sens des liste veut dire l'element de sortie.
        - token dans le sens des boucle iterative c'est assez claire je crois.  
    
*/

public class Fusion {

    private Queue<Double> FILE =new ArrayDeque<>();

    public Fusion(String[] r){
        for (String token : r) {
            this.FILE.offer(Double.parseDouble(token));
        }

        this.FILE = this.trier(this.FILE, 1);
    }

    // NB:  pour dire aue c'est une liste de File qui contient de des Doubles on utilitse la syntaxe en desous 
    public List<Queue<Double>> scinder(Queue<Double> file) {
        // Initialisation
        List<Queue<Double>> res = new ArrayList<>();
        Queue<Double> file1 = new ArrayDeque<>();
        Queue<Double> file2 = new ArrayDeque<>();
    
        int compteur = 0;
        int size = file.size();
        int mid = size / 2;
    
        // Répartition des éléments
        while (!file.isEmpty()) {
            Double token = file.poll(); // je retire le token
            if (compteur < mid) {
                file1.offer(token); // première moitié
            } else {
                file2.offer(token); // seconde moitié
            }
            compteur++;
        }
    
        // On ajoute les deux files dans la liste résultat
        res.add(file1);
        res.add(file2);
    
        return res;
    }
    

    public Queue<Double> fusionner(Queue<Double> file1, Queue<Double> file2, int depth) {
        // Pour l'affichage visuel de la récursion
        String indent = "    ".repeat(depth);
        System.out.println(indent + "'''fusion''' de " + file1 + " et " + file2);
    
        // File résultat
        Queue<Double> res = new ArrayDeque<>();
    
        // On prend le premier élément de chaque file (et on le garde en mémoire)
        Double token1 = file1.poll();
        Double token2 = file2.poll();
    
        // Tant qu'il reste des éléments dans les deux files
        while (token1 != null && token2 != null) {
            if (token1 <= token2) {
                res.offer(token1);        // On garde le plus petit
                token1 = file1.poll();    // On recharge le suivant dans la file1
            } else {
                res.offer(token2);
                token2 = file2.poll();    // On recharge le suivant dans la file2
            }
        }
    
        // S’il reste un élément "en attente" dans l’une des files
        if (token1 != null) {
            res.offer(token1);
        }
        if (token2 != null) {
            res.offer(token2);
        }
    
        // On vide complètement les restes (si une file n’est pas finie)
        while (!file1.isEmpty()) {
            res.offer(file1.poll());
        }
        while (!file2.isEmpty()) {
            res.offer(file2.poll());
        }
    
        System.out.println(indent + "--> " + res);
        return res;
    }
    
    

    public Queue<Double> trier(Queue<Double> file, int depth){
        String indent = "    ".repeat(depth); // indentation selon la profondeur
        System.out.println(indent + "tri_fusion(" + file + ")");

        // cas de base file de deja triée
        if(file.size() <= 1){
            System.out.println(indent + "--> " + file);
            return file;
        }

        Queue<Double> res = new ArrayDeque<>();
        Queue<Double> file1;
        Queue<Double> file2;

        // Etape 1:  Je scinde la file en deux sousfile
        List<Queue<Double>> sousFiles = this.scinder(file);
        file1 = sousFiles.get(0);
        file2 = sousFiles.get(1);
        System.out.println(indent + file1 + " " + file2);


        // Etape 2: Je trie recursivement les deux sousfile 
        file1 = trier(file1, depth+1);
        file2 = trier(file2, depth+1);

    


        // Etape 3: Je fusionne les deux sousFile triées
        res = fusionner(file1, file2, depth+1);   
        System.out.println(indent + "--> " + res);
  

        return res;
    }

    // getter
    public Queue<Double> getFILE(){
        return this.FILE;
    }
}


