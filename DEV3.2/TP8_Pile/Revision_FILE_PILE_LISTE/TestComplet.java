

public class  TestComplet{
    public static void main(String[] args) {
        MaListeChainee<Integer> liste = new MaListeChainee<>();

        liste.ajouter(10);
        liste.ajouter(20);
        liste.ajouter(30);
        System.out.println("Taille = " + liste.taille());
        System.out.println("Element 1 = " + liste.get(1));
        for (int x : liste) {
            System.out.println(x);
        }
    }

}