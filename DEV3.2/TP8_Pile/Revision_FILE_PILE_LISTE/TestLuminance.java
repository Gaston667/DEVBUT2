import java.awt.Color;

public class TestLuminance {
    public static void main(String[] args) {

        MaListeChainee<Color> couleurs = new MaListeChainee<>();

        // Générer 5 couleurs aléatoires
        for (int i = 0; i < 5; i++) {
            int r = (int)(Math.random() * 256);
            int g = (int)(Math.random() * 256);
            int b = (int)(Math.random() * 256);

            couleurs.ajouter(new Color(r, g, b));
        }

        // Afficher luminance de chaque couleur
        for (Color c : couleurs) {
            int luminance = 21 * c.getRed() + 72 * c.getGreen() + 7 * c.getBlue();
            System.out.println("Couleur : " + c + " → luminance = " + luminance);
        }
    }
}
