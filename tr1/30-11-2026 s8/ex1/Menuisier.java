
final public class Menuisier extends Personne {
    Menuisier(String nom) {
        super(nom);
    }

    public void affiche() {
        super.affiche();
        System.out.println(" Menuisier");
    }
}
