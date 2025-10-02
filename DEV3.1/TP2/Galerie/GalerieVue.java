import javax.swing.*;

public class GalerieVue extends JFrame {

    private JLabel label;

    public GalerieVue() {
        //Configuration de la fenetre 
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        

        // J'ajoute cree et jajoute l'image cas un
        label = new JLabel();
        add(label);
    }

    // Remplace le JLabel actuel par un nouveau
    public void remplaceLabel(JLabel nouveauLabel) {
        if (label != null) {
            remove(label);
        }
        label = nouveauLabel;
        add(label);
        revalidate();
        repaint();
    }

    public JLabel getLabel() {
        return this.label;
    }
}
