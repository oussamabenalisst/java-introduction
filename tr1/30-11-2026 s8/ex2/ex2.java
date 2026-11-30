public class ex2 {
    public static void main(String[] args) {
        Forme2d d1 = new Disque((float) 50.0, "#FFFF");
        Forme2d c1 = new Carre("#FF05", (float) 13.5);
        System.out.println(
                "le Disque d1 de aire " + d1.aire() + " de perimetre"
                        + d1.perimetre());
        System.out.println(
                "le carre c1 de aire " + c1.aire() + " de perimetre " + c1.perimetre());

    }
}
