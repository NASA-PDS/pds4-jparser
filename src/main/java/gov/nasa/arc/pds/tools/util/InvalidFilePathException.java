package gov.nasa.arc.pds.tools.util;

/**
 * Signals that a path passed to a file utility is not valid for the operation, for example a
 * file that is not a child of the given base directory, or a file that is not a directory. This
 * extends {@link RuntimeException} so that existing callers that catch the core exception keep
 * working.
 */
public class InvalidFilePathException extends RuntimeException {

  private static final long serialVersionUID = 1L;

  /**
   * Creates a new instance.
   *
   * @param message the exception message
   */
  public InvalidFilePathException(String message) {
    super(message);
  }
}
