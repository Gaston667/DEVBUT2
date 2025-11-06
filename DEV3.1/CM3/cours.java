import javax.swing.*;
import java.awt.*;

public class Cours {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Exemple GridBagLayout");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);

        JPanel conteneur = new JPanel();
        conteneur.setLayout(new GridBagLayout());

        JButton b = new JButton("OK");
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;      // la plage de cellules commence à la première colonne
        gbc.gridy = 1;      // la plage de cellules commence à la deuxième ligne
        gbc.gridwidth = 2;  // la plage de cellules englobe deux colonnes
        gbc.gridheight = 1; // la plage de cellules englobe une seule ligne
        gbc.fill = GridBagConstraints.NONE;     // n'occupe pas tout l'espace de la plage
        gbc.anchor = GridBagConstraints.CENTER; // se place au centre de la plage
        gbc.weightx = 1.0;  // souhaite plus de largeur si possible
        gbc.weighty = 0.0;  // n'a pas besoin de hauteur supplémentaire
        gbc.insets = new Insets(5, 5, 5, 5);    // laisse 5 pixels de vide autour du composant
        conteneur.add(b, gbc);

        frame.add(conteneur);
        frame.setVisible(true);
    }
}