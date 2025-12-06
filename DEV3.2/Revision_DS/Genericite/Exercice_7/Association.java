public class Association<E> {
    private E element;
    private int frequence;

    public Association(E element, int frequence){
        this.element = element;
        this.frequence = frequence;
    }

    public E getElement(){
        return this.element;
    }

    public int getFrequence(){
        return this.frequence;
    }
}
