/*
    Crée une classe Boite paramétrée par un type T qui contient un attribut contenu.
    Elle doit permettre de stocker et de récupérer un élément de n’importe quel type.
*/ 

public class Main_boite {
    public static void main(String[] args) {
        Boite<String> b1 = new Boite<>("Café");
        Boite<Integer> b2 = new Boite<>(42);

        System.out.println(b1.getContenu());
        System.out.println(b2.getContenu());
    }
}
