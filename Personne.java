package tp3.ex4;

class Personne implements Homme {
    private String nom, prenom;

    Personne(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    public void identity() {
        System.out.println("Je suis Personne: " + prenom + " " + nom);
    }

    public String getNom() {
        return this.nom;
    }

    public String getPrenom() {
        return this.prenom;
    }
}
