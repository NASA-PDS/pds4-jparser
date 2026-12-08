package gov.nasa.pds.label.object;

/**
 * Signals that an image operation was requested on a PDS4 Array data object that is not an image
 * of the required kind (for example Array_2D_Image). This extends
 * {@link UnsupportedOperationException} so that existing callers keep working.
 */
public class NotAnImageException extends UnsupportedOperationException {

  private static final long serialVersionUID = 1L;

  /**
   * Creates a new instance.
   *
   * @param message the exception message
   */
  public NotAnImageException(String message) {
    super(message);
  }
}
