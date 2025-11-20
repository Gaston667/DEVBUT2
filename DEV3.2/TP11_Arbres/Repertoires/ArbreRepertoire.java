import java.io.File;

public class ArbreRepertoire {
    public File repertoire;
    public ArbreRepertoire(File file){
        repertoire = file;

        // Verifions si le repertoire existe
        if (repertoire.exists()) {
            if (repertoire.isDirectory()) {
                // je liste tout les ficher present dans le repertoire
                File[] tabFiles = repertoire.listFiles();
                
                // Je Distingue les repertoires et les fichiers
                for (File file : tabFiles) {
                    if (file.isDirectory()) {
                        
                    }
                }  
            }else{
                System.err.println(" " + arg + " n'est pas un repertoire");
            }
        }else{
            System.err.println("Le repertoire n'existe pas");
        }
    }
     
} 