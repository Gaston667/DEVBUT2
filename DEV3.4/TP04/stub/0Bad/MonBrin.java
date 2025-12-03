/** 
    MonBrin code un brin d'ADN sous forme de liste simplement chaînée.

    Plusieurs instances de MonMaillon reliées convenablement forment une structure de liste simplement chaînée contenant pour chaque maillon le nom de la base.

    On n'utilise pas java.util et on recode tout.

    Cette version a un problème : la navigation n'est pas raisonnable
*/
public class MonBrin {

    private MonMaillon racine; // ajouter par diallo

    //Le constructeur fabrique un brin à partir du premier maillon p;
    public MonBrin(MonMaillon p){
        // Diallo implemente le brin
        this.racine = p; 
    }

    public MonMaillon getDebut(){
       // Implementer par Diallo
       return this.racine;
    }
    
    /** et pour naviguer? 
        On pourrait implémenter l'interface iterator de java.util ici
    **/
       

}


