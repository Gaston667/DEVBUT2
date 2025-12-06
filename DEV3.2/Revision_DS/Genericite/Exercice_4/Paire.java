public class Paire<C, V> {
    private C cle;
    private V valeur;

    public Paire(C c, V v){
        this.cle = c;
        this.valeur =v;
    }


    @Override
    public String toString(){
       return "{ "+ this.cle +" : "+ this.valeur +" }";
    }
}
