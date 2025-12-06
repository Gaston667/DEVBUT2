/*
    Crée une classe Paire<K, V> qui stocke deux éléments de types potentiellement différents : une clé et une valeur.
    Ajoute des accesseurs et une méthode toString() lisible.
*/ 
public class Main_paire {
    /*
        Exercice 5 – Méthode avec type joker
        Écris une méthode afficherPaire qui prend une Paire<?> et affiche son contenu, sans se soucier du type.
    */ 

    public static void afficherPaire(Paire<?,?> p){
        System.out.println(p);
    }
    public static void main(String[] args) {

        // Exo4
        Paire<String, Integer> note = new Paire<>("Maths", 18);
        Paire<Integer, String> joueur = new Paire<>(7, "Ronaldo");

        System.out.println(note);
        System.out.println(joueur);

        // Exo5

        Paire<String, Integer> p1 = new Paire<>("x", 10);
        Paire<Double, Double> p2 = new Paire<>(2.5, 3.14);

        afficherPaire(p1);
        afficherPaire(p2);


    }

}
