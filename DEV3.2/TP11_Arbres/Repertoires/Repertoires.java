import java.io.File;

public class Repertoires {
    
    public static void main(String[] args) {

        // Defense
        if (args.length != 1) {
            System.err.println("Il faut un repertoire");
        }
        
        // Je recupère l'entrer de l'utilisateur 
        String arg = args[0];
        File repertoire = new File(arg);
         // Verifions si le repertoire existe
         if (repertoire.exists()) {
            if (repertoire.isDirectory()) {
                ArbreRepertoire arbre = new ArbreRepertoire(repertoire);
                arbre.afficherArbre();
            }else{
                System.err.println(" " + arg + " n'est pas un repertoire");
            }
        }else{
            System.err.println("Le repertoire n'existe pas");
        }
    }

}
