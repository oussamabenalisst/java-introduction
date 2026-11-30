
final public class Menuisier extends Personne {
    Menuisier(String nom) {
        super(nom);
    }

    public void affiche() {
        System.out.println("Je suis " + nom + " le Menuisier\n");
    }
}
