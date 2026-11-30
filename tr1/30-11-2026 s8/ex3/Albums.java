
final public class Albums extends Livre {
    Boolean[] page_coloriee = new Boolean[10];

    Albums() {
        for (Boolean boolean1 : page_coloriee) {
            boolean1 = false;
        }
    }

    public Boolean colorier(int i) {
        if (super.estNeuf()) {
            return false;
        }
        return page_coloriee[i];
    }
    
}
