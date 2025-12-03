import java.util.Iterator;
import java.util.NoSuchElementException;

/** 
MonBrinIterator 

gère la navigation dans un Brin d'ADN

*/
public class MonBrinIterator implements Iterator<Base> {

    //Le constructeur de base retourne un brin à une base;
    public MonBrinIterator(MonBrin brin){
    }
    
    /** Pour naviguer? 
        On implémente l'interface iterable de java.util ici
        L'avantage c'est que c'est standard et tout le monde comprendra sans trop de mal comment la navigation fonctionne.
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


