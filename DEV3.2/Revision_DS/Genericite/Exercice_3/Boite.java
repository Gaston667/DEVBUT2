public class Boite <T> {
    private T contenu;

    public Boite(T c){
        this.contenu = c;
    }


    public T getContenu(){
        return this.contenu;
    }
}
