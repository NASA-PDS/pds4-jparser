package gov.nasa.pds.objectAccess;

/**
 * Signals that a PDS4 label does not contain a requested element (for example a File_Area_Observational
 * at a given index, or a file area for a given data file), or contains a label type that is not
 * supported by an operation.
 */
public class LabelContentException extends Exception {

  private static final long serialVersionUID = 1L;

  /**
   * Creates a new instance.
   *
   * @param message the exception message
   */
  public LabelContentException(String message) {
    super(message);
  }
}
