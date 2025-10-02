public class GalerieApp {
    public static void main(String[] args) {
        String paths[] = {
            "cat-20104_256.gif",
            "cat-20731_256.gif",
        };

        GalerieVue vue = new GalerieVue();
        GalerieModel model = new GalerieModel(paths);
        GalerieControleur controleur = new GalerieControleur(model, vue);
        vue.setVisible(true);
    }
}
