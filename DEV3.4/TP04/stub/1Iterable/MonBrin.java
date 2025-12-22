import java.util.Iterator;
import java.util.NoSuchElementException;
/** 
    MonBrin code un brin d'ADN sous forme de liste simplement chaînée.

    Plusieurs instances de MonMaillon reliées convenablement forment une structure de liste simplement chaînée contenant pour chaque maillon le nom de la base.

    On n'utilise pas java.util et on recode tout.

    Cette version a un problème : la structuration et la navigation sont dans la même classe.
*/
public class MonBrin implements Iterator<Base>{

    private MonMaillon racine; /* -> Diallo */
    private MonMaillon index;

    public MonBrin(MonMaillon p){
        /* Implementer par Dialloa */
        this.racine = p ;
        this.index = this.racine;
    }

    public MonMaillon getDebut(){
       /*Implementer par Dialloa */
       return this.racine;
    }
    

    // rappel : on met @Override pour dire au compilateur qu'on veut surcharger (en particulier c'est le cas quand on implémente une interface)
    // ce n'est pas nécessaire dans ce cas mais ça permet d'avoir des messages d'alerte si on se trompe (typo dans le nom de la méthode ...)
    // voir https://stackoverflow.com/questions/94361/when-do-you-use-javas-override-annotation-and-why
    @Override
    public boolean hasNext(){
        /* Implementer par Diallo */
        return this.index != null;
    }

    @Override
    public Base next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }

        Base current = index.getBase();
        this.index = index.getSuiteMaillon();
        return current;
    }

}




