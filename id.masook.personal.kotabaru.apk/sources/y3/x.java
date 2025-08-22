package y3;

public final class x extends Exception {
    public x(Exception exc) {
        super("Error thrown initializing StaticLayout " + exc.getMessage(), exc);
    }
}
