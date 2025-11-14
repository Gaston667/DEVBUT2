import java.util.Iterator;
import java.util.NoSuchElementException;

public class MaFileIterator<T> implements Iterator<T> {

    private Node<T> courant;
    private MaFile<T> file;

    public MaFileIterator(MaFile<T> file) {
        this.file = file;
        this.courant = file.peekNode(); // je commence au début de la file
    }

    @Override
    public boolean hasNext() {
        return (courant != null);
    }

    @Override
    public T next() {
        if (courant == null) {
           return null;
        }

        T valeur = courant.valeur;
        courant = courant.next;
        return valeur;
    }
}
