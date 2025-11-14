// Noeud privé pour représenter chaque élément de la pile
public class Node<T>{
    T valeur;   
    Node<T> next; // Référence au noeud suivant

    Node(T valeur){ // Constructeur
        this.valeur = valeur;
        this.next = null;
    }
}