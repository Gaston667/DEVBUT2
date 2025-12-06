public class Association<E>{
    private E element;
    private int frequence;
    private Association<E> suivant;

    public Association(E e, int f){
        this.element = e;
        this.frequence = f;
        this.suivant = null;
    }

    public E getElement(){
        return this.element;
    }
    public void setElement(E elt ){
        this.element = elt;
    }
    public int getFrequence(){
        return this.frequence;
    }
    public void setFrequence(int f){
        this.frequence = f;
    }

    public Association<E> getSuivant(){
        return this.suivant;
    }

    public void  setSuivant(Association<E> s){
        this.suivant = s;
    }

    @Override
    public String toString() {
        StringBuilder res = new StringBuilder();

        res.append("(")
            .append(this.element)
            .append(", ")
            .append(this.frequence)
            .append(")");

        return res.toString();
    }

}


