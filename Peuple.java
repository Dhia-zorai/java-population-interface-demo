package tp3.ex4;


class Peuple {
    private Homme[] pays;
    private int nbHommes;

    public Peuple() {
        pays = new Homme[100];
        nbHommes = 0;
    }

    public void naissance(Homme h) {
        if (nbHommes < 100) {
            pays[nbHommes] = h;
            nbHommes++;
        } else {
            System.out.println("Le pays est plein !");
        }
    }

    public void explorer() {
        for (int i = 0; i < nbHommes; i++) {
            pays[i].identity();
        }
    }
}

