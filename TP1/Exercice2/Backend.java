

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Backend {
    // Config de la base
    final String url = "jdbc:mariadb://dwarves.iut-fbleau.fr/dialloa";
    final String login = "dialloa";
    final String password = "CAMcode@2025#";

    // Constantes pour index de colonnes
    final int COL_NOM = 1;         
    final int COL_TOTAL = 2;        

        

    // Requête: pays avec le plus de points cumulés
    private static final String SQL_WINNER =
        "SELECT p.p_nom, SUM(v.points) AS total " +
        "FROM s3_tp1_dev_Vote v " +
        "JOIN s3_tp1_dev_Pays p ON p.p_id = v.competiteur_id " +
        "GROUP BY p.p_id, p.p_nom " +
        "ORDER BY total DESC " +
        "LIMIT 1";
    ;
    
    public Backend(){}

    // Renvoie [nom, total] ou null si rien
    public String[] getWinner(){
        Connection cnx = null;  
        PreparedStatement pst = null;
        ResultSet rs = null;

        // Jutilise un seul bloc try pour sqlexception et ClassNotFoundException
        try {            
            // Connexion
            cnx = DriverManager.getConnection(url, login, password);
            pst = cnx.prepareStatement(SQL_WINNER);
                rs = pst.executeQuery();

                if (rs.next()) {
                    String nom = rs.getString(COL_NOM);
                    String total_points = rs.getString(COL_TOTAL);
                    return new String[]{nom, total_points};
                }

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        } finally {
            // Fermeture des ressources
            try { if (rs != null) rs.close(); } catch (SQLException ignore) {}
            try { if (pst != null) pst.close(); } catch (SQLException ignore) {}
            try { if (cnx != null) cnx.close(); } catch (SQLException ignore) {}
        }
        return null;
    }
}
