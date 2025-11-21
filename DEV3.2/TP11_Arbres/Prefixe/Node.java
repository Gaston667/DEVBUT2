
import java.io.File;

public class Node {
    private File valeur;
    private Node[] fils;
    public Node(File f){
        this.valeur = f;
        if (f.isDirectory()) {
            File[] listeFiles = f.listFiles();
            if (listeFiles != null) {
                this.fils = new Node[listeFiles.length];
                for (int i = 0; i < listeFiles.length; i++) {
                    // Créer un nouveau nœud enfant pour chaque fichier/dossier
                    Node enfant = new Node(listeFiles[i]);
                    // Ajouter l'enfant au tableau des fils
                    this.fils[i] = enfant;
                }
            }else{
                this.fils = null; // Pas de fils si le répertoire est vide
            }
        }else{
            this.fils = null; // Pas de fils si c'est un fichier
        }
    }

    public File getvaleur(){
        return this.valeur;
    }

    public Node[] getfils(){
        return this.fils;
    }
}
