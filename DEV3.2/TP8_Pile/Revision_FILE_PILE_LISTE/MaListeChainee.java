import java.util.Iterator;

public class MaListeChainee<T> implements Iterable<T> {
    public Noeud<T> racine;  

    public MaListeChainee(){
        this.racine = null;
    }

    public void ajouter(T x){
        // si la liste est vide
        if (this.racine == null) {
            this.racine = new Noeud<>(x, null);
        }else{
            Noeud<T> lecteur = this.racine;
            while(lecteur.suivant != null){
                lecteur = lecteur.suivant;
            }
            // creation du nouveau node
            lecteur.suivant = new Noeud<>(x,null);
        }
    }

    public T get(int i){
        Noeud<T> lecteur = this.racine;
        for (int j = 0; j != i; j++) {
            lecteur = lecteur.suivant;
        }
        return lecteur.valeur;
    }

    public int taille(){
        Noeud<T> lecteur = this.racine;
        int len = 0;
        while(lecteur != null){
            len++;
            lecteur = lecteur.suivant;
        }

        return len;
    }


    // Implementation de iterator
    @Override
    public Iterator<T> iterator(){
        return new MonIterateur<T>(this.racine);
    }
}
