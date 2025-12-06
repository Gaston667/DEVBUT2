
import java.util.ArrayList;
import java.util.List;

public class Main_exo7 {
    public static <E> String frequences(E tab[]){
        String res = "";
        List<Association<E>> associations =new ArrayList<>();
           
        for (int i = 0; i < tab.length; i++) {
            int frequence = 0;
            boolean existe = false;
            for (Association<E> association : associations) {
                if (association.getElement().equals(tab[i])) {
                    existe = true; 
                    break;
                }
            }
            if(!existe){
                for (int j = i; j < tab.length; j++) {
                    if (tab[i].equals(tab[j])) {
                        frequence++;
                    }
                }
                // A la fin je fais l'association
                Association<E> asso =new  Association<>(tab[i], frequence);
                associations.add(asso);
            }
        }
        // Partie lecture
        res += "[";
        for (Association<E> association : associations) {
            res += " ("+association.getElement()+","+association.getFrequence()+")";
        }
        res += " ]";
        return res;
    }

    public static void main(String[] args) {
        String[] mots = {"a", "b", "a", "a", "b"};
        System.out.println(frequences(mots));

        Integer[] nombres = {1, 2, 1, 3, 2, 1};
        System.out.println(frequences(nombres));

        Double[] doubles = {1.4, 2.6, 1.7, 1.4, 2.6, 1.0};
        System.out.println(frequences(doubles));

    }
}
