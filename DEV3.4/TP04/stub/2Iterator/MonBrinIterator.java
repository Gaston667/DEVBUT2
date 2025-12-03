import java.util.Iterator;
import java.util.NoSuchElementException;

/** 
MonBrinIterator 

gère la navigation dans un Brin d'ADN

*/
public class MonBrinIterator implements Iterator<Base> {
    
    public MonBrinIterator(MonMaillon m){
        throw new UnsupportedOperationException("cette méthode n'est pas implémentée");
    }
    
    /** Pour naviguer? 
        On implémente l'interface iterable de java.util ici
        L'avantage c'est que c'est standard et tout le monde comprendra sans trop de mal comment la navogation fonctionne.
    **/
    @Override
    public boolean hasNext(){
        throw new UnsupportedOperationException("cette méthode n'est pas implémentée");
    }

    @Override
    public Base next() {
        throw new UnsupportedOperationException("cette méthode n'est pas implémentée");
    }
 
}


