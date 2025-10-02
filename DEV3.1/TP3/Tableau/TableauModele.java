import java.sql.*;
import java.util.*;

class TableauModele {
    // Une liste qui stocke les paires (module, champ)
    private final  List<String[]> donnees = new ArrayList<>();
    // Identifiants de connexion
    private final String url = "jdbc:mariadb://dwarves.iut-fbleau.fr/dialloa";
    private final String utilisateur = "dialloa";
    private final String motDePasse = "CAMcode@2025#";

    // Méthode pour charger depuis la BDD
    public void chargerDepuisBDD() {
        try {
            // se connecter à la BDD
            Connection cnx = DriverManager.getConnection(this.url, this.utilisateur, this.motDePasse);
            // exécuter un SELECT
            String sql = "SELECT c.code_champ, m.code_module " +
                         "FROM s3_tp3_dev_champ c " +
                         "NATURAL JOIN s3_tp3_dev_module m";
            PreparedStatement pst = cnx.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            // parcourir les résultats
            while (rs.next()) {
                String codeChamp = rs.getString("code_champ");
                String codeModule = rs.getString("code_module");
                // remplir la liste donnees
                this.donnees.add(new String[]{codeModule, codeChamp});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
       
        
    }

    // Méthode pour donner les données au contrôleur
    public List<String[]> getDonnees() {
        return donnees;
    }
}

