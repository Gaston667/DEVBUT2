import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Victoire {

    public static void refresh(Backend b, JLabel Lnom, JLabel Ltotal){
        String[] gagnant = b.getWinner();
        if (gagnant != null) {
            Lnom.setText(gagnant[0]);
            Ltotal.setText(gagnant[1]);
        }else {
            Lnom.setText("—");
            Ltotal.setText("0");
        }
    }

    public static void main(String[] args) {

        //Creation de la fenetre
        JFrame fen =new JFrame("Question 2 — Victoire");
        fen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fen.setSize(280, 280);
        fen.setLocationRelativeTo(null);
       


        final JLabel lblNom   = new JLabel("-", SwingConstants.CENTER);
        final JLabel lblTotal = new JLabel("0", SwingConstants.CENTER);
        final JButton btnRef  = new JButton("🗘");
        final Backend backend = new Backend();

        // Sytle
        lblNom.setFont(lblNom.getFont().deriveFont(Font.PLAIN, 28f));
        lblTotal.setFont(lblTotal.getFont().deriveFont(Font.BOLD, 40f));
        btnRef.setPreferredSize(new Dimension(52, 40));
        btnRef.setFont(btnRef.getFont().deriveFont(Font.BOLD, 18f));


        // Layout
        JPanel center = new JPanel(new GridLayout(2,1,0,8));
        center.add(lblNom);
        center.add(lblTotal);

        // Mise en place de l'ecouteur
        btnRef.addActionListener(
            (ActionEvent e) -> refresh(backend, lblNom, lblTotal) // quand on clique sur rqfraichir
        );

        JPanel root = new JPanel(new BorderLayout(8,8));
        root.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        root.add(center, BorderLayout.CENTER);
        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(btnRef);
        root.add(south, BorderLayout.SOUTH);

        
        // fusion avec la fenetre
        fen.setContentPane(root);
        fen.setVisible(true);
        refresh(backend, lblNom, lblTotal); // premier affichage

    }
   
    
}
