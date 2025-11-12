
import java.util.AbstractQueue;
import java.util.Iterator;

// implémentation d'une pile (LIFO) en utilisant une liste chaînée
/*
 * Pourquoi AbstractQueue ?
 *   - C'est une classe abstraite qui fournit une implémentation partielle de l'interface Queue.
 *  - En héritant de AbstractQueue, on est obligé de définir certaines méthodes essentielles comme offer, poll, peek et size.
 *  - mais dans ce exemple on n'implementera que les trois methode donne en cours.
 */
public class MaFile<T> extends AbstractQueue<T>{

    // Noeud privé pour représenter chaque élément de la pile
    private static class Node<T>{
        T valeur;   
        Node<T> suivant; // Référence au noeud suivant

        Node(T valeur){ // Constructeur
            this.valeur = valeur;
            this.suivant = null;
        }
    }

    private Node<T> head; // Référence la tête de la pile (le premier élément ajouté)
    private Node<T> tail;   // Référence au bas de la pile  (le dernier élément ajouté)
    private int taille;    // Nombre d'éléments dans la pile

    public MaFile(){
        this.head = null;
        this.tail = null;
        this.taille = 0;

    }


    // Section des méthodes abstraites à implémenter
    @Override
    public boolean offer(  T e) {
        /*
         * Rappel : offer ajoute un élément à la structure de données.
         *      Donc on cree un nouveau noeud avec la valeur e
         *     Si la file est vide (head est null), on initialise head et tail au nouveau noeud.
         *     Sinon, on ajoute le nouveau noeud à la fin de la file (après tail) et on met à jour tail.
         *     On incrémente la taille de la file.
         */

         // Création d'un nouveau noeud
        Node<T> newnode = new Node<>(e);
        // Si la file est vide
        if (head == null) {
            this.head = newnode;
            this.tail = newnode;
        } else {
            this.tail.suivant = newnode; // Ajouter le nouveau noeud à la fin
            this.tail = newnode;         // Mettre à jour tail
        }
        this.taille++; 
        
        return true;
    }
    @Override
    public T poll() {
        // TODO Auto-generated method stub
        return null;
    }
    @Override
    public boolean isEmpty() {
        if(this.taille == 0){
            return true;
        }
        return false;
    }
    
    // ------------------------------
    @Override
    public Iterator<T> iterator() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public T peek() {
        // TODO Auto-generated method stub
        return null;
    }
    @Override
    public int size() {
        // TODO Auto-generated method stub
        return 0;
    }


}
