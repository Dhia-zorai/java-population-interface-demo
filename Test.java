package tp3.ex4;

public class Test{
    public static void main(String[] args) {
        Peuple atlantis = new Peuple();

        Personne p1 = new Personne("John", "Doe");
        Personne p2 = new Personne("Jane", "Doe");
        Client c1 = new Client("Lilian", "Alisson", 1001);
        Client c2 = new Client("Rod", "Reggie", 1002);

        
        atlantis.naissance(p1);
        atlantis.naissance(p2);
        atlantis.naissance(c1);
        atlantis.naissance(c2);

        // Printing
        System.out.println("exploration du pays:");
        atlantis.explorer();
    }
}

