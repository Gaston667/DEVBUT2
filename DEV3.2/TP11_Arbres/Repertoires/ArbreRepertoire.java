/*  Pour ne pas que j'ai de confusion je precise que ce fichier est le fichier gere
    la structure arbre. Donc le nom arbreRepertoire c'est juste une decision sinon c'est arbre tout court  */

import java.io.File;

public class ArbreRepertoire {
    public File repertoir_Racine;
    public Node racineNode;

    public ArbreRepertoire(File file){
        this.repertoir_Racine = file;

        // je construit l'arbre a partir du repertoire racine
        // creation du node racine et ensuite on cree les nodes fils
        this.racineNode = new Node(this.repertoir_Racine);
    }

    public void afficherArbre(){
        afficherArbreRecursif(racineNode, 0);
    }


    public void afficherArbreRecursif(Node nodeCourant,int indent){
        // on va afficher l'arbre a partir de la racine
        System.out.println(" ".repeat(indent) + nodeCourant.getvaleur().getName());
        

        // si le node courant a des fils on les affiche
        if(nodeCourant.getfils() != null){
            for(Node fils : nodeCourant.getfils()){
                afficherArbreRecursif(fils, indent + 3);
            }
        }
        
    }

     
} 