public class Vehicule {
    private String matricule;
    private int num_porte;

    Vehicule(String n, int no) throws IllegalArgumentException, PorteException {
        if (n == null)
            throw new IllegalArgumentException("object matricule null");
        else
            this.matricule = n;
        if (no <= 0)
            throw new IllegalArgumentException("object no <= 0");
        else if (no > 5)
            throw new PorteException("n>5");
        else
            this.num_porte = no;
    }

    public void set_num_porte(int n) throws PorteException {
        if (n > 5)
            throw new PorteException("n>5");
        else
            this.num_porte = n;
    }

    public static void main(String[] args) {
        try {
            Vehicule v = new Vehicule("null", 5);
            Vehicule v1 = new Vehicule("test", 2);
            v1.set_num_porte(6);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (PorteException e) {
            System.err.println(e.getMessage());
        }
    }

}
