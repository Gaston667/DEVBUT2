package Exercice1;
import java.sql.*;

public class Vote {
    public static void main(String[] args) {

        // Config de la base
        final String url = "jdbc:mariadb://dwarves.iut-fbleau.fr/dialloa";
        final String login = "dialloa";
        final String password = "CAMcode@2025#";

        // Constantes pour index de colonnes
        final int COL_P_ID = 1;          // pour SELECT p_id
        final int COL_VOTANT_NOM = 1;    // pour SELECT p.p_nom
        final int COL_POINTS = 2;        // pour SELECT v.points

        // Vérification des arguments
        if (args.length != 1) {
            System.out.println("Usage: java -cp \"/export/documents/mariadb-client.jar:.\" Vote <NomPays>");
            return;
        }
        String nomCompetiteur = args[0];

        Connection cnx = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        final String FMT = "  %-12s %4s%n"; // format d'affichage


        // Jutilise un seul bloc try pour sqlexception et ClassNotFoundException
        try {
            /* Charger le driver, Java ne savait pas automatiquement “découvrir” le pilote, 
            donc il fallait charger explicitement sa classe. c'est plus le cas de nos jour*/
            Class.forName("org.mariadb.jdbc.Driver");

            // Connexion
            cnx = DriverManager.getConnection(url, login, password);

            // 1) Trouver l'id du compétiteur
            String sqlId = "SELECT p_id FROM s3_tp1_dev_Pays WHERE p_nom = ?";
            pst = cnx.prepareStatement(sqlId);
            pst.setString(1, nomCompetiteur);
            rs = pst.executeQuery();

            int competiteurId;
            if (rs.next()) {
                competiteurId = rs.getInt(COL_P_ID);
            } else {
                System.out.println("Pays inconnu : " + nomCompetiteur);
                return;
            }
            rs.close();
            pst.close();

            // 2) Récupérer les votes
            String sqlVotes =
                "SELECT p.p_nom, v.points " +
                "FROM s3_tp1_dev_Vote v " +
                "JOIN s3_tp1_dev_Pays p ON p.p_id = v.votant_id " +
                "WHERE v.competiteur_id = ? " +
                "ORDER BY p.p_nom";

            pst = cnx.prepareStatement(sqlVotes);
            pst.setInt(1, competiteurId);
            rs = pst.executeQuery();

            int total = 0;
            while (rs.next()) {
                String votant = rs.getString(COL_VOTANT_NOM);
                int pts = rs.getInt(COL_POINTS);
                System.out.printf(FMT, votant, String.valueOf(pts));
                total += pts;
            }

            System.out.printf(FMT, "", "---");
            System.out.printf(FMT, "Total", String.valueOf(total));

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        } finally {
            // Fermeture des ressources
            try { if (rs != null) rs.close(); } catch (SQLException ignore) {}
            try { if (pst != null) pst.close(); } catch (SQLException ignore) {}
            try { if (cnx != null) cnx.close(); } catch (SQLException ignore) {}
        }
    }
}
