import javax.swing.*;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class TableauVue extends JFrame {
    private DefaultTableModel modeltab = new DefaultTableModel();
    
    // composants graphiques (JTable ou JPanel en grille)
    public TableauVue() {
        super("Tableau Vue");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        // initialiser les composants graphiques
        modeltab.addColumn("Code Champ");
        modeltab.addColumn("Code Module");

        JTable tableau = new JTable(modeltab);
        add(new JScrollPane(tableau));
    }

    public void afficher(List<String[]> donnees) {
        // utiliser la liste pour remplir le tableau graphique
        for (String[] paire : donnees) {
            modeltab.addRow(paire);
        }
    }
} 
