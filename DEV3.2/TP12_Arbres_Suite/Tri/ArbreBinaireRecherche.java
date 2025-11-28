
public class ArbreBinaireRecherche {
    private Node<Integer>  racine;

    public ArbreBinaireRecherche(){
        this.racine = null;
    }

    // Method pour inserrer un  noeud
    public void insertion(Integer valeur){
        this.racine = insertionRecursif(this.racine, valeur);
    }

    public Node<Integer> insertionRecursif(Node<Integer> courant,Integer valeur){
        // cas de base : Si notre abr est vide on creer un nouveau noeud
        if (courant == null) {
            Node<Integer> res =new Node<>(valeur);
            return res;
        }

        // cas recursif: Si, l'arbre n'est pas vide je le parcours
        if (valeur < courant.getValeur()){
            // si la valeur est inferieur a la valeur du noeud courant alors je parcours le sous arbre gauche du node courant
            Node<Integer> res = insertionRecursif(courant.getFilsGauche(), valeur);
            courant.setFilsGauche(res);
        }else if (valeur < courant.getValeur()){
            // si la valeur est inferieur a la valeur du noeud courant alors je parcours le sous arbre gauche du node courant
            Node<Integer> res = insertionRecursif(courant.getFilsDroit(), valeur);
            courant.setFilsDroit(res);
        }else if(valeur == courant.getValeur()){
            // Si les deux sont egaux je peut incrementer un compteur car un abr ne repete pas les element 
            courant.incrementCompteur();
        }

        public

        


    }
    
}