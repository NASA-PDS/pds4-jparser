package gov.nasa.pds.objectAccess.table;

/**
 * Signals that a PDS4 table field definition is inconsistent (for example a declared field length
 * that does not match its data type, or an offset outside the record), or that a value is not
 * valid for the field. This extends {@link IllegalArgumentException} so that existing callers that
 * catch the core exception keep working.
 */
public class InvalidFieldException extends IllegalArgumentException {

  private static final long serialVersionUID = 1L;

  /**
   * Creates a new instance.
   *
   * @param message the exception message
   */
  public InvalidFieldException(String message) {
    super(message);
  }
}
