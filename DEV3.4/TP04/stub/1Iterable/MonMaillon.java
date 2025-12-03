/** 
    MonMaillon code un maillon d'un brin d'ADN.
    plusieurs instances reliées convenablement forment une structure de liste simplement chaînée contenant pour chaque maillon le nom de la base.
    On n'utilise pas java.util et on recode tout.

*/
public class MonMaillon {

    /* Diallo ajoute les attribut */
    private Base base;
    private MonMaillon next;

    public MonMaillon(Base b){
        /* implementer par Diallo */
        this.base =b;
        this.next = null;
    }

    public MonMaillon(Base b, MonMaillon l){
       /* Implementer par diallo */
       this.base = b;
       this.next = l;
    }

    public Base getBase(){
       /* implementer par Diallo */
       return this.base;
    }

    public MonMaillon getSuiteMaillon(){
        return this.next;
    }
    
}


