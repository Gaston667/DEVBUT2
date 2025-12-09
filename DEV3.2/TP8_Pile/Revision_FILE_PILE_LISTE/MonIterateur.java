
import java.util.Iterator;

public class MonIterateur<T> implements Iterator<T> {
    public Noeud<T> lecteur;
    public MonIterateur(Noeud<T> racine){
        this.lecteur = racine;
    }

    @Override
    public boolean hasNext(){
        return (this.lecteur != null);
    }

    @Override
    public T next(){
        T res = this.lecteur.valeur;
        this.lecteur = this.lecteur.suivant;
        return res;
    }
}
