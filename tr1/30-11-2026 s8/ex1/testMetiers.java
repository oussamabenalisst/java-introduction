
public class testMetiers {
    public static void main(String[] args) {
        Personne[] personnes = new Personne[3];
        personnes[0] = new Menuisier("ali");
        personnes[1] = new Plombier("sami");
        personnes[2] = new Menuisier("med");
        for (Personne personne : personnes)
            personne.affiche();
        
    }
}
