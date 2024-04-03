package businesslogic;

public class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String message) {
        // calling the constructor of parent Exception
        super(message);
    }
}


