import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JLabel;

public class GalerieControleur implements MouseListener {

    public GalerieModel model;
    public GalerieVue vue;

    public GalerieControleur(GalerieModel m, GalerieVue v){
        this.model = m;
        this.vue = v;

        // Affiche la première image en créant un nouveau JLabel
        JLabel lbl = new JLabel(model.getimage());
        vue.remplaceLabel(lbl);
        // Ajout de l'écouteur 
        lbl.addMouseListener(this);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        int width = vue.getLabel().getWidth();
        if (e.getX()  > width / 2) {
            model.suivante();
        } else {
            model.precedente();
        }

        // Crée un nouveau JLabel pour la nouvelle image
        JLabel newlbl = new JLabel(model.getimage());
        vue.remplaceLabel(newlbl);
        newlbl.addMouseListener(this);
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {  
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }
}
