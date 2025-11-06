public class AppFusion {
    public static void main(String[] args) {
        // Vérifie qu'au moins un paramètre a été donné
        if (args.length == 0) {
            System.out.println("Erreur : veuillez entrer au moins un nombre réel (Double) en paramètre.");
            return;
        }

        // Création de l'objet Fusion avec les arguments
        Fusion f = new Fusion(args);
        
        System.out.println(f.getFILE());
    }
}
