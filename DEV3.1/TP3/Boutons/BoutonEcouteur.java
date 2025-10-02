// Ecouteur pour gerer la fermeture de la fenetre
import java.awt.event.*;
import javax.swing.*;

public class BoutonEcouteur extends WindowAdapter {
    @Override
    public void windowClosing(WindowEvent e) {
        // Actions à effectuer avant la fermeture de la fenêtre
        int choix = JOptionPane.showConfirmDialog(
            null, // parent component qui sert de reference pour centrer la boite de dialogue null = centrer sur l'ecran
            "Voulez-vous vraiment fermer l'application ?",
            "Confirmation",
            JOptionPane.YES_NO_OPTION // Options Oui et Non
        );
        // Fermer l'application
        if (choix == JOptionPane.YES_OPTION) {
            BoutonsVue vue = (BoutonsVue) e.getSource();
            vue.dispose(); // Ferme la fenêtre
            System.exit(0); // Termine l'application
        }
    }
}