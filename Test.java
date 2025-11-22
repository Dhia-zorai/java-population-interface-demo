package tp3.ex4;

public class Test{
    public static void main(String[] args) {
        Peuple agartha = new Peuple();

        Personne p1 = new Personne("bill", "Head");
        Personne p2 = new Personne("kan", "ye");
        Client c1 = new Client("floyd", "droid", 1001);
        Client c2 = new Client("charlie", "kirkinator", 1002);

        // Ajout dans le pays
        agartha.naissance(p1);
        agartha.naissance(p2);
        agartha.naissance(c1);
        agartha.naissance(c2);

        // pays
        System.out.println("exploration du pays:");
        agartha.explorer();
    }
}
