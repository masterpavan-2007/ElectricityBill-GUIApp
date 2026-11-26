/** Custom checked exception thrown when meter readings or inputs are invalid. */
public class InvalidReadingException extends Exception {
    public InvalidReadingException(String message) {
        super(message);
    }
}
