import java.awt.*;
import javax.swing.*;

public class BoutonsVue extends JFrame {
    private JButton bouton1;
    private JButton bouton2;
    private JButton bouton3;
    private JButton bouton4;
    private JButton bouton5;

    public BoutonsVue() {
        bouton1 = new JButton("1");
        bouton2 = new JButton("2");
        bouton3 = new JButton("3");
        bouton4 = new JButton("4");
        bouton5 = new JButton("5");

        // Je definis des tailles preferentielles des boutons
        bouton1.setPreferredSize(new Dimension(120, 80));
        bouton2.setPreferredSize(new Dimension(120, 80));
        bouton3.setPreferredSize(new Dimension(120, 80));
        bouton4.setPreferredSize(new Dimension(120, 80));
        bouton5.setPreferredSize(new Dimension(120, 80));

        // Creation du panel principal et configuration du layout
        JPanel conteneur = new JPanel();
        conteneur.setLayout(new GridBagLayout());
         
        // Creation du GridBagConstraints pour configurer les contraintes
            // La notice de montage du premier bouton (GridBagConstraints)
            // Il ocupe (0,0) et (1,0)
            GridBagConstraints gbc1 = new GridBagConstraints(); 
            gbc1.gridx = 0; // Colonne 0
            gbc1.gridy = 0; // Ligne 0
            gbc1.gridwidth = 2; // Largeur de 2 cellules donc il est sur les colonnes 0 et 1
            gbc1.fill = GridBagConstraints.BOTH; // Le bouton remplit toute la cellule

            // La notice de montage du deuxieme bouton (GridBagConstraints)
            // Il ocupe (2,0) et (2,1)
            GridBagConstraints gbc2 = new GridBagConstraints();
            gbc2.gridx = 2; // Colonne 2
            gbc2.gridy = 0; // Ligne 0
            gbc2.gridheight = 2; // Hauteur de 2 cellules donc il est sur les lignes 0 et 1
            gbc2.fill = GridBagConstraints.BOTH; // Le bouton remplit toute la cellule

            // La notice de montage du troisieme bouton (GridBagConstraints)
            // Il ocupe (1,2) et (2,2)
            GridBagConstraints gbc3 = new GridBagConstraints();
            gbc3.gridx = 1; // Colonne 1
            gbc3.gridy = 2; // Ligne 2
            gbc3.gridwidth = 2; // Largeur de 2 cellules donc il est sur les colonnes 1 et 2
            gbc3.fill = GridBagConstraints.BOTH; // Le bouton remplit toute la cellule

            // La notice de montage du quatrieme bouton (GridBagConstraints)
            // Il ocupe (0,1) et (1,1)
            GridBagConstraints gbc4 = new GridBagConstraints();
            gbc4.gridx = 0; // Colonne 0
            gbc4.gridy = 1; // Ligne 1
            gbc4.gridheight = 2; // Hauteur de 2 cellules donc il est sur les lignes 1 et 2
            gbc4.fill = GridBagConstraints.BOTH; // Le bouton remplit toute la cellule

            // La notice de montage du cinquieme bouton (GridBagConstraints)
            // Il ocupe (1,1)
            GridBagConstraints gbc5 = new GridBagConstraints();
            gbc5.gridx = 1; // Colonne 1
            gbc5.gridy = 1; // Ligne 1
            gbc5.fill = GridBagConstraints.BOTH; // Le bouton remplit toute la cellule

        // Ajout des boutons au panel avec les contraintes
        conteneur.add(bouton1, gbc1);
        conteneur.add(bouton2, gbc2);
        conteneur.add(bouton3, gbc3);
        conteneur.add(bouton4, gbc4);
        conteneur.add(bouton5, gbc5);


        // This the main window settings
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        //this.setSize(400, 400);
        this.add(conteneur);
        this.pack(); // Ajuste la taille de la fenêtre en fonction du contenu

    }
    
}
