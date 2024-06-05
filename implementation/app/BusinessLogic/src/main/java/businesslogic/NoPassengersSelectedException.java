package businesslogic;

public class NoPassengersSelectedException extends Exception {
    public NoPassengersSelectedException(String message) {
        super(message);
    }
}
