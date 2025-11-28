package TP12_Arbres_Suite.Tri;
public class Node <T> {
    private T valeur;
    private int compteur;
    private Node<T> filsGauche;
    private Node<T> filsDroit;

    public Node(T valeur){
        this.valeur = valeur;
        this.filsGauche = null;
        this.filsDroit = null;
    }

    public boolean isOperateur(){
        return this.valeur.equals("+") || this.valeur.equals("-") || 
               this.valeur.equals("x") || this.valeur.equals("/");
    }

    public void setFilsGauche(Node<T>  node){
        this.filsGauche = node;
    }

    public void setFilsDroit(Node<T> node){
        this.filsDroit = node;
    }

    public Node<T>  getFilsGauche(){
        return this.filsGauche;
    }

    public Node<T>  getFilsDroit(){
        return this.filsDroit;
    }

    public T getValeur() {
        return this.valeur;
    }

    public void incrementCompteur(){
        this.compteur++;
    }
}
