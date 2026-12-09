package gov.nasa.arc.pds.tools.util;

/**
 * Signals that a file or directory passed to a file search utility does not exist. This extends
 * {@link RuntimeException} so that existing callers that catch the core exception keep working.
 */
public class SourceFileNotFoundException extends RuntimeException {

  private static final long serialVersionUID = 1L;

  /**
   * Creates a new instance.
   *
   * @param message the exception message
   */
  public SourceFileNotFoundException(String message) {
    super(message);
  }
}
