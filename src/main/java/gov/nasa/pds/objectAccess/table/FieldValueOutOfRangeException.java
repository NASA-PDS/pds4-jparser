package gov.nasa.pds.objectAccess.table;

/**
 * Signals that the value of a PDS4 table field does not fit in the requested Java numeric type
 * (for example a 16-bit binary field read as a byte). This extends {@link NumberFormatException}
 * so that existing callers that catch the core exception keep working.
 */
public class FieldValueOutOfRangeException extends NumberFormatException {

  private static final long serialVersionUID = 1L;

  /**
   * Creates a new instance.
   *
   * @param message the exception message
   */
  public FieldValueOutOfRangeException(String message) {
    super(message);
  }
}
