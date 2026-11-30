
final public class Plombier extends Personne {
    Plombier(String nom) {
        super(nom);
    }

    public void affiche() {
        System.out.println("Je suis " + nom + " le Plombier\n");
    }
}
