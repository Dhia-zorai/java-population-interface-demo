package tp3.ex4;

class Client extends Personne{
    private int numero;

    Client(String nom,String prenom,int num){
        super(nom,prenom);
        this.numero=num;
    }

    public void identity() {
        System.out.println("Client n°" + numero + ": " + getPrenom() + " " + getNom());
    }

}
