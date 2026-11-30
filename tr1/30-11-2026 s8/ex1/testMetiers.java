
public class testMetiers {
    public static void main(String[] args) {
        Personne[] personnes = new Personne[3];
        Personne[0] = new Menuisier("ali");
        Personne[1] = new Plombier("sami");
        Personne[2] = new Menuisier("med");
        for (Personne i : personnes.length) {
            personnes[i].affiche();
        }
    }
}
