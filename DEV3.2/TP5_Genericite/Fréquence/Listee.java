public class Listee<E> {
    private Association<E> racine;

    public Listee(Association<E> racine){
        this.racine = racine;
    }

    public void ajouter(E element) {
        // Si la liste est vide (aucune racine encore)
        if (this.racine == null) {
            // On crée le premier maillon (élément + fréquence 1)
            this.racine = new Association<>(element, 1);
            // On quitte la méthode : rien d'autre à faire
            return;
        }
        // Sinon, on démarre au début de la liste
        Association<E> current = this.racine;

        // On parcourt la chaîne jusqu'au dernier maillon
        while (current.getSuivant() != null) {
            // Si l'élément existe déjà dans la liste
            if (current.getElement().equals(element)) {
                // On incrémente sa fréquence
                current.setFrequence(current.getFrequence() + 1);
                //Et on sort de la méthode (pas besoin d'ajouter un nouveau maillon)
                return;
            }
            //On passe au maillon suivant
            current = current.getSuivant();
        }

        // Si on arrive ici, c’est que l’élément n’était pas présent
        // (on est maintenant sur le dernier maillon de la chaîne)
        //Il faut encore vérifier le dernier maillon (car le while s'arrête avant lui)
        if (current.getElement().equals(element)) {
            // Si le dernier a le même élément, on incrémente aussi
            current.setFrequence(current.getFrequence() + 1);
            return;
        }

        //Sinon, on ajoute un nouveau maillon à la fin de la liste
        Association<E> nouveauNode = new Association<>(element, 1);
        current.setSuivant(nouveauNode);
    }

    @Override
    public String toString() {
        //Cas particulier : liste vide
        if (this.racine == null) {
            return "[]"; // rien à afficher
        }

        // On prépare une chaîne pour accumuler les éléments
        StringBuilder res = new StringBuilder("[ ");

        // On démarre au premier maillon (la racine)
        Association<E> current = this.racine;

            // On parcourt la liste jusqu’à la fin
            while (current != null) {
                // On ajoute l’élément et sa fréquence au texte
                res.append("(")
                .append(current.getElement())
                .append(", ")
                .append(current.getFrequence())
                .append(")");

                // S’il y a encore un maillon après, on met un séparateur pour la lisibilité
                if (current.getSuivant() != null) {
                    res.append(" -> ");
                }

                // On avance dans la liste
                current = current.getSuivant();
            }

            // Fin du parcours, on ferme la chaîne
            res.append(" ]");

            // On renvoie la chaîne complète sous forme de texte
            return res.toString();
        }

    }

