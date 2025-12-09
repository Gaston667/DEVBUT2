public class Noeud<E> {
    E valeur;
    Noeud<E> suivant;

    Noeud(E v, Noeud<E> s) {
        this.valeur = v; 
        this.suivant = s; 
    }
}
