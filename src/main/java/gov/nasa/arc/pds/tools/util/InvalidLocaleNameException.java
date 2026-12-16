package gov.nasa.arc.pds.tools.util;

/**
 * Signals that a locale name is not of the form LL[_CC][_VVV]. This extends {@link RuntimeException}
 * so that existing callers that catch the core exception keep working.
 */
public class InvalidLocaleNameException extends RuntimeException {

  private static final long serialVersionUID = 1L;

  /**
   * Creates a new instance.
   *
   * @param message the exception message
   */
  public InvalidLocaleNameException(String message) {
    super(message);
  }
}
