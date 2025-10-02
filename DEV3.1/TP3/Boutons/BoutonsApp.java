
public class BoutonsApp {
    public static void main(String[] args) {
        BoutonsVue vue = new BoutonsVue();
        vue.setVisible(true);
        // Ajout d'un listener pour gérer la fermeture de la fenêtre
        vue.addWindowListener(new BoutonEcouteur());
    }
}
