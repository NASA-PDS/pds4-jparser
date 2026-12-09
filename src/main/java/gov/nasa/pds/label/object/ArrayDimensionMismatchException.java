package gov.nasa.pds.label.object;

/**
 * Signals that an access to a PDS4 Array data object used a number of indices that differs from
 * the number of axes declared in the label. This extends {@link IllegalArgumentException} so that
 * existing callers that catch the core exception keep working.
 */
public class ArrayDimensionMismatchException extends IllegalArgumentException {

  private static final long serialVersionUID = 1L;

  /**
   * Creates a new instance.
   *
   * @param message the exception message
   */
  public ArrayDimensionMismatchException(String message) {
    super(message);
  }
}
