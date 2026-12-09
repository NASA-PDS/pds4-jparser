package gov.nasa.pds.label.object;

/**
 * Signals that a requested position lies outside the axis lengths declared for a PDS4 Array data
 * object. This extends {@link ArrayIndexOutOfBoundsException} so that existing callers that catch
 * the core exception keep working.
 */
public class ArrayPositionOutOfRangeException extends ArrayIndexOutOfBoundsException {

  private static final long serialVersionUID = 1L;

  /**
   * Creates a new instance.
   *
   * @param message the exception message
   */
  public ArrayPositionOutOfRangeException(String message) {
    super(message);
  }
}
