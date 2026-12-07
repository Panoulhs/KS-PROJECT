package gr.hua.dit.mycitygov.exception;

/** Αντιστοιχεί σε HTTP 404 (και όταν ο πόρος ανήκει σε άλλον χρήστη, για να μη διαρρέει η ύπαρξή του). */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
