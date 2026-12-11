package che.arshin.checkup.exception;

public class MultipleModificationException extends RuntimeException{
    public MultipleModificationException(String message) {
        super(message);
    }
}