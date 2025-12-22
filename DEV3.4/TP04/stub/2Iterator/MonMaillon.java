/** 
    MonMaillon code un maillon d'un brin d'ADN.
    plusieurs instances reliées convenablement forment une structure de liste simplement chaînée contenant pour chaque maillon le nom de la base.
    On n'utilise pas java.util et on recode tout.

*/
public class MonMaillon {

    private Base base;
    private MonMaillon next;

    //Le constructeur de base retourne un brin à une base;
    public MonMaillon(Base b){
        this.base = b;
        this.next = null;
    }

    // Le constructeur évolué ajoute une base à un brin.
    public MonMaillon(Base b, MonMaillon l){
        this.base = b;
        this.next = l;
    }

    public Base getBase(){
        return this.base;
    }

    public MonMaillon getSuiteMaillon(){
        return this.next;
    }
    
}


