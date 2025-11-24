
import java.io.File;

public class Node {
    private char valeur;
    private Node filsGauche;
    private Node filsDroit;

    public Node(char v, Node g, Node d){
        this.valeur = valeur;
        this.filsGauche = g;
        this.filsDroit = d;
    }

    public Node(int v, Node g, Node d){
        this.valeur = valeur;
        this.filsGauche = g;
        this.filsDroit = d;
    }

    public Node getFilsDroit() {
        return filsDroit;
    }

    public Node getFilsGauche() {
       return filsGauche;
    }

    public char getValeur() {
       return valeur;
    }
}
