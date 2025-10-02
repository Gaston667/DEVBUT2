
import javax.swing.*;

public class GalerieModel extends JFrame{
    private ImageIcon[] images;
    private int index = 0;
    
    public GalerieModel(String paths[]){
        images = new ImageIcon[paths.length];
        for (int i = 0; i < paths.length; i++) {
            images[i] = new ImageIcon(paths[i]);
        }

    }

    // Tu vois bien ce qu'elle fait orhhhh!
    public ImageIcon getimage(){
        return images[index];
    }

    // Methode pour passer a limage suivante 
    public void suivante(){
        index = (index + 1 ) % images.length; 
    }
    // Methode pour passer a limage precedente 
    public void precedente(){
        index = (index - 1 + images.length ) % images.length; 
    }
}
