package gov.nasa.pds.objectAccess.table;

/**
 * Signals that a field of a PDS4 table cannot be read or written as the requested Java type, for
 * example reading a binary floating-point field as an integer. This extends
 * {@link UnsupportedOperationException} so that existing callers that catch the core exception
 * keep working.
 */
public class UnsupportedFieldOperationException extends UnsupportedOperationException {

  private static final long serialVersionUID = 1L;

  /**
   * Creates a new instance.
   *
   * @param message the exception message
   */
  public UnsupportedFieldOperationException(String message) {
    super(message);
  }
}
