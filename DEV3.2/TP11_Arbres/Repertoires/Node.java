
import java.io.File;

public class Node {
    private int valeur;
    private Node abrG;
    private Node abrD;
    public Node(int v){
        this.abrG = null;
        this.abrD = null;
        this.valeur = v;
    }

    public void ajouter_un_enfant(Node courant, Node G, Node D){
        courant.abrD = D;
        courant.abrG = G;
    }

    public int getvaleur(){
        return this.valeur;
    }

    public Node getSg(){
        return this.abrG;
    }

    public Node getSd(){
        return this.abrD;
    }
}
