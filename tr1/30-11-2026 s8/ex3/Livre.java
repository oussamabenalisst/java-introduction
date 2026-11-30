public class Livre {
    String title, auter, proprietaire = "";

    public Boolean estNeuf() {
        return proprietaire.equals("");
    }

    public void acheter(String p) {
        proprietaire = p;
    }

}
