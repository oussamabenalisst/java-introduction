final public class Disque extends Forme2d {
    float rayon;

    Disque(float rayon, String c) {
        super(c);
        this.rayon = rayon;
    }

    public float rayon() {
        return rayon;
    }

    public float diametre() {
        return rayon * 2;
    }

    public float aire() {
        return (float) (Math.PI * rayon * rayon);
    }

    public float perimetre() {
        return (float) (2 * Math.PI * rayon);
    }

}
