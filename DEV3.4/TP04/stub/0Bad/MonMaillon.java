/** 
    MonMaillon code un maillon d'un brin d'ADN.
    plusieurs instances reliées convenablement forment une structure de liste simplement chaînée contenant pour chaque maillon le nom de la base.
    On n'utilise pas java.util et on recode tout.

*/
public class MonMaillon {

    // Diallo creer les attributs
    private Base value;
    private MonMaillon next;

    //Le constructeur de base retourne un brin à une base;
    public MonMaillon(Base b){
        
        // Diallo rempli initialise les attributs
        this.value = b;
        this.next = null;
    }

    // Le constructeur évolué ajoute une base à un brin.
    public MonMaillon(Base b, MonMaillon l){
        /*Diallo implmente le constructeur avancer 
         qui ajoute un nouveau à laliste chainé
        */

        this.next = l;
        this.value = b;
    }

    public Base getBase(){
        /* Diallo a modifié ici */
        return this.value;
    }

    public MonMaillon getSuiteMaillon(){
        /* Diallo a modifiée ici */
        return this.next;
    }
    
}


