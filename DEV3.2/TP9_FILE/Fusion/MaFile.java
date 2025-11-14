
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

        // Je veux pas de null comme valeur dans ma file 
        if(e == null){
            return false; // pour plus de performance
        }

        // Création d'un nouveau noeud
        Node<T> newnode = new Node<>(e);
      
        // Si la file est vide
        if (head == null) {
            this.head = newnode;
            this.tail = newnode;
        } else {
            this.tail.next = newnode; // Ajouter le nouveau noeud à la fin
            this.tail = newnode;         // Mettre à jour tail
        }
        this.taille++; 
        
        return true;
    }
    @Override
    public T poll() {
        /*
         * Rappel : poll retire un élément à la structure de données.
         *     Si la file est vide on renvoie null
         *     sinon on recupere la valeur du node en tete et on met à jour head.
         *     Si après cela, la file devient vide on met a jour head et tail
         *     On décrémente la taille de la file.
         */
        T res;
        if(head == null){
            // La file est vide
            return null;
        }else{

            res = this.head.valeur;
            this.head = this.head.next;

            // Si après cela, la file devient vide
            if (this.head == null) {
                this.tail = null;
            }
            
            this.taille -= 1; //  On décrémente la taille de la file.

        }

        return res;
    }

    @Override
    public boolean isEmpty() {
        if(this.taille == 0){
            return true;
        }
        return false;
    }
    
    // Sert a faire les boucle enumerative
    @Override
    public Iterator<T> iterator() {
        return new MaFileIterator<>(this);
    }


    @Override
    public T peek() {
        // Si la file est vide, on renvoie null
        if (this.head == null) {
            return null;
        }

        // Sinon, on renvoie simplement la valeur du premier élément
        return this.head.valeur;
    }

    public Node<T> peekNode() {
        return this.head;
    }
    

    @Override
    public int size() {
        // TODO Auto-generated method stub
        return 0;
    }


}
