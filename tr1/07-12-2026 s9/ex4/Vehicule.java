public class Vehicule {
    private String matricule;
    private int num_porte;

    Vehicule(String n, int no) throws IllegalArgumentException {
        if (n == null)
            throw new IllegalArgumentException("object matricule null");
        else
            this.matricule = n;
        if (no < 0)
            throw new IllegalArgumentException("object matricule null");
        else
            this.num_porte = no;
    }

    public static void main(String[] args) {
        try {
            Vehicule v = new Vehicule(null, 5);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

}
