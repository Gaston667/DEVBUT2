//import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
//import java.util.Queue;
//import java.util.Queue;


/* 
    Pour comprendre les commentaires: 
        - token dans le sens des liste veut dire l'element de sortie.
        - token dans le sens des boucle iterative c'est assez claire je crois.  
    
*/

public class Fusion <T extends Comparable<T>> {

    //private Queue<T> FILE =new ArrayDeque<>();
    private MaFile<T> FILE =new MaFile<>();
    private boolean verbose = true;

    public Fusion(MaFile<T> file){
        this.FILE = this.trier(file, 1);
    }

    public Fusion(MaFile<T> file, boolean verbose){
        this.verbose = verbose;
        this.FILE = this.trier(file, 1);
    }

    // NB:  pour dire aue c'est une liste de File qui contient de des types generiques on utilitse la syntaxe en desous 
    public List<MaFile<T>> scinder(MaFile<T> file) {
        // Initialisation
        List<MaFile<T>> res = new ArrayList<>();
        MaFile<T> file1 = new MaFile<>();
        MaFile<T> file2 = new MaFile<>();

        int compteur = 0; // sert à alterner

        // Répartition directe en une seule passe
        while (!file.isEmpty()) {
            T token = file.poll();

            // un sur deux : pair file1, impair 
            if (compteur % 2 == 0) {
                file1.offer(token);
            } else {
                file2.offer(token);
            }

            compteur++;
        }

        if (verbose) {
            System.out.println("Scinder en alternant les éléments (" + compteur + " éléments au total)");
        }

        // Ajout des deux sous-files dans la liste résultat
        res.add(file1);
        res.add(file2);

        return res;
    }

    

    public MaFile<T> fusionner(MaFile<T> file1, MaFile<T> file2, int depth) {
        // Pour l'affichage visuel de la récursion
        String indent = "    ".repeat(depth);
        if(verbose) System.out.println(indent + "'''fusion''' de " + file1 + " et " + file2);
    
        // File résultat
        MaFile<T> res = new MaFile<>();
    
        // On prend le premier élément de chaque file (et on le garde en mémoire)
        T token1 = file1.poll();
        T token2 = file2.poll();
    
        // Tant qu'il reste des éléments dans les deux files
        while (token1 != null && token2 != null) {
            if (token1.compareTo(token2) <= 0) {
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
    
        // On vide complètement les restes (si une file n'est pas finie)
        while (!file1.isEmpty()) {
            res.offer(file1.poll());
        }
        while (!file2.isEmpty()) {
            res.offer(file2.poll());
        }
    
        if(verbose) System.out.println(indent + "--> " + res);
        return res;
    }
    
    

    public MaFile<T> trier(MaFile<T> file, int depth){
        String indent = "    ".repeat(depth); // indentation selon la profondeur
        if(verbose) System.out.println(indent + "tri_fusion(" + file + ")");

        // CAS DE BASE 1 : File vide
        T token = file.poll();
        if(token == null){
            if(verbose) System.out.println(indent + "--> file vide (cas de base 1)");
            return file;
        }
        
        // CAS DE BASE 2 : File avec un seul élément
        T secondToken = file.poll();
        if(secondToken == null){
            // Remettre le premier élément dans la file
            file.offer(token);
            if(verbose) System.out.println(indent + "--> file triée avec 1 élément (cas de base 2)");
            return file;
        }
        // Remettre les deux éléments dans la file
        file.offer(token);
        file.offer(secondToken);

        MaFile<T> res = new MaFile<>();
        MaFile<T> file1;
        MaFile<T> file2;

        // Etape 1:  Je scinde la file en deux sousfile
        List<MaFile<T>> sousFiles = this.scinder(file);
        file1 = sousFiles.get(0);
        file2 = sousFiles.get(1);
        if(verbose) System.out.println(indent + file1 + " " + file2);


        // Etape 2: Je trie recursivement les deux sousfile 
        file1 = trier(file1, depth+1);
        file2 = trier(file2, depth+1);

    


        // Etape 3: Je fusionne les deux sousFile triées
        res = fusionner(file1, file2, depth+1);   
        if(verbose) System.out.println(indent + "--> " + res);
  

        return res;
    }

    // getter
    public MaFile<T> getFILE(){
        return this.FILE;
    }
}


