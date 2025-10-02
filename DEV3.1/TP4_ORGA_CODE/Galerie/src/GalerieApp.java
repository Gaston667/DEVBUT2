public class GalerieApp {
    public static void main(String[] args) {
        String paths[] = {
            "res/cat-20104_256.gif",
            "res/cat-20731_256.gif",
        };

        GalerieVue vue = new GalerieVue();
        GalerieModel model = new GalerieModel(paths);
        GalerieControleur controleur = new GalerieControleur(model, vue);
        vue.setVisible(true);
    }
}
