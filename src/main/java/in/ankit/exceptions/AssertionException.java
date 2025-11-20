package in.ankit.exceptions;

import java.util.Map;

public abstract class AssertionException extends RuntimeException {

  /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
  private final String field;

  protected AssertionException(String field, String message) {
    super(message);
    this.field = field;
  }

  public abstract AssertionErrorType type();

  public String field() {
    return field;
  }

  public Map<String, String> parameters() {
    return Map.of();
  }
}
