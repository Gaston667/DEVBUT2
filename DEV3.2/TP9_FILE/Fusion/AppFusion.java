
public class AppFusion {
    public static void main(String[] args) {
        // Vérifie qu'au moins un paramètre a été donné
        if (args.length == 0) {
            System.out.println("Erreur : veuillez entrer au moins un nombre réel (Double) en paramètre.");
            return;
        }

        // Création d'une file de Doubles
        MaFile<Double> file = new MaFile<>();
        
        // Conversion des arguments en Double et ajout dans la file
        for (String arg : args) {
            try {
                file.offer(Double.parseDouble(arg));
            } catch (NumberFormatException e) {
                System.out.println("Erreur : '" + arg + "' n'est pas un nombre valide.");
                return;
            }
        }

        // Création de l'objet Fusion avec la file
        Fusion<Double> f = new Fusion<>(file, false); // false pour désactiver l'affichage
        if (f.getFILE()== null) {
            System.out.println("La file est vide.");
        } else {
            System.out.println("Résultat trié : " + f.getFILE());
        }
        
    }
}
