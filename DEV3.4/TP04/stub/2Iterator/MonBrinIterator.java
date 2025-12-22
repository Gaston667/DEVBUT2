import java.util.Iterator;
import java.util.NoSuchElementException;

/** 
MonBrinIterator 

gère la navigation dans un Brin d'ADN

*/
public class MonBrinIterator implements Iterator<Base> {
    
    private MonMaillon current;
    
    public MonBrinIterator(MonMaillon m){
        this.current = m;
    }
    
    /** Pour naviguer? 
        On implémente l'interface iterable de java.util ici
        L'avantage c'est que c'est standard et tout le monde comprendra sans trop de mal comment la navogation fonctionne.
    **/
    @Override
    public boolean hasNext(){
        return this.current != null;
    }

    @Override
    public Base next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Base b = current.getBase();
        current = current.getSuiteMaillon();
        return b;
    }
 
}


