package gov.nasa.pds.objectAccess.table;

/**
 * Signals that a field index lies outside the fields (or field repetitions) defined for a PDS4
 * table record. This extends {@link ArrayIndexOutOfBoundsException} so that existing callers that
 * catch the core exception keep working.
 */
public class FieldIndexOutOfRangeException extends ArrayIndexOutOfBoundsException {

  private static final long serialVersionUID = 1L;

  /**
   * Creates a new instance.
   *
   * @param message the exception message
   */
  public FieldIndexOutOfRangeException(String message) {
    super(message);
  }
}
