import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;

/** feuille du motif composite */
public class Chef extends Person {

    /* Algassimou */
    private List<Person> subalterne;


    public boolean addSubalterne(Person p){
        /* Complete par Algassimou */
        // on revoie un true parce que collectionle demande mais par defaut add le gere dans arrlist donc le add renvoir un bolean
        return subalterne.add(p);
    }


    
    /** constructeur
     *
     * @param n fun factor
     *
     */ 
    public Chef(int n){
        super(n);
        // d'autres choses peut-être.
        /* ALgassimou */
        s subalterne = new ArrayList<>();
    }

    
    /** 
     * La meilleure fête avec moi, c'est la meilleure fête sans mes subalternes pour eux plus moi. 
     *
     * @return retourne la valeur de la meilleure fête en invitant seulement les gens dont cette personne est le ou la supérieure hiérarchique, mais pas elle.
     *
     */ 
    public int bestPartyWithoutMe() {

        // Si déjà calculé → on renvoie la valeur
        if (super.memoBestPartyWithoutMe != null)
            return super.memoBestPartyWithoutMe;

        int sum = 0;
        for (Person p : subalterne) {
            sum += p.bestParty();
        }

        super.memoBestPartyWithoutMe = sum;
        return sum;
    }

    /**
     *  La meilleure fête est soit sans moi (c'est l'union des meilleures fêtes de mes subalternes). 
     *  soit c'est la meilleure fête avec moi.
     *
     * @return la valeur de la meilleure fête en invitant seulement les gens dont cette personne est le ou la supérieure hiérarchique (peut-être avec elle).
     *
     */ 
    public int bestParty() {

        // Si déjà calculé
        if (super.memoBestParty != null)
            return super.memoBestParty;

        // OPTION 1 : je viens (mémo possible)
        if (super.memoBestPartyWithMe == null) {

            int withMe = this.getFunFactor();

            for (Person p : subalterne) {
                withMe += p.bestPartyWithoutMe();
            }

            super.memoBestPartyWithMe = withMe;
        }

        // OPTION 2 : je ne viens pas
        int withoutMe = bestPartyWithoutMe();

        // Meilleur des deux
        super.memoBestParty = Math.max(super.memoBestPartyWithMe, withoutMe);

        return super.memoBestParty;
    }


    /* Le Prof dit creer un fonction qui socupe du calcule et de 
    Transformer mes best en gettter */
    
}


