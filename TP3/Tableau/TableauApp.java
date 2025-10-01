public class TableauApp {
    public static void main(String[] args) {
        TableauModele modele = new TableauModele();
        modele.chargerDepuisBDD();
        TableauVue vue = new TableauVue();
        vue.afficher(modele.getDonnees());
        vue.setVisible(true);
    }
}
