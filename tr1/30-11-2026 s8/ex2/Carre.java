final public class Carre extends Forme2d {
    protected float cote;

    Carre(String c, float cote) {
        super(c);
        this.cote = cote;
    }

    public float adequat() {
        return cote;
    }

    public float aire() {
        return (float) (cote * cote);
    }

    public float perimetre() {
        return (float) cote * 4;
    }

}
