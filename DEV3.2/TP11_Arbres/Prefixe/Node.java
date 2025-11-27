public class Node {
    private String valeur;
    private Node filsGauche;
    private Node filsDroit;

    public Node(String valeur){
        this.valeur = valeur;
        this.filsGauche = null;
        this.filsDroit = null;
    }

    public boolean isOperateur(){
        return this.valeur.equals("+") || this.valeur.equals("-") || 
               this.valeur.equals("x") || this.valeur.equals("/");
    }

    public void setFilsGauche(Node node){
        this.filsGauche = node;
    }

    public void setFilsDroit(Node node){
        this.filsDroit = node;
    }

    public Node getFilsGauche(){
        return this.filsGauche;
    }

    public Node getFilsDroit(){
        return this.filsDroit;
    }

    public String getValeur() {
        return this.valeur;
    }
}
