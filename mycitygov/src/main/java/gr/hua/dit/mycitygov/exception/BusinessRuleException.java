package gr.hua.dit.mycitygov.exception;

/* Παραβίαση επιχειρησιακού κανόνα. Αντιστοιχεί σε HTTP 400/409. Είναι RuntimeException, άρα προκαλεί rollback. */
public class BusinessRuleException extends RuntimeException {
    public BusinessRuleException(String message) {
        super(message);
    }
}
