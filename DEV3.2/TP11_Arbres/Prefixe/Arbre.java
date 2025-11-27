import java.util.ArrayDeque;
import java.util.Deque;

public class Arbre {
    Node racine;

    // je Construit l'arbre a partir d'une expression psotfixé
    public void construireDepuisPostfixe(String[] expression){
        Deque<Node> pile =new ArrayDeque<>();
        // pour chaque token si c'est une operande je crée un node et je le place dans ma pile,
        // c'est un operateur je creer son node je depile mes deux operande et je les place à g et à d de l'operateur
        for (String valeur : expression) {
            // je crée le node contenant la valeur et je l'empile à la fin
            Node node =new Node(valeur);
           
            //Si ce node est un opérateur (si il contient valeur = +*/- )
            if (node.isOperateur()){
                node.setFilsDroit(pile.poll()); // l'odre compte aussi droit puis gauche ici
                node.setFilsGauche(pile.poll());
            }
            
            pile.offer(node); // ja fais le offer ici pour eviter d'avoir un operatuer qui contient comme fis operande et un operatuer

        }
        racine = pile.pop();        
    }

    public String versPrefixe(){
        return construireDepuisPrefixeRecursif(this.racine).trim();
    }

    public String construireDepuisPrefixeRecursif(Node r){
        // cas de base
        if (r == null) {
            return "";
        }

        // En prefixé: c'est l'operateur puis fils gauche puis fils droit
        if (r.isOperateur()) {
            return r.getValeur() + " " + 
                    construireDepuisPrefixeRecursif(r.getFilsGauche()) + 
                    " " + construireDepuisPrefixeRecursif(r.getFilsDroit());
        }else{ // si c'est pas un operateur
            return  r.getValeur();
        }
    }

    public void afficherArbre(){
        afficherArbreRecursif(racine, 0);
    }

    public void afficherArbreRecursif(Node racine, int Depth){

    }
}
