package in.ankit.exceptions;

public class NullElementInCollectionException extends AssertionException {

  /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

  public NullElementInCollectionException(String field) {
    super(field, message(field));
  }

  private static String message(String field) {
    return new StringBuilder().append("The field \"").append(field).append("\" contains a null element").toString();
  }

  @Override
  public AssertionErrorType type() {
    return AssertionErrorType.NULL_ELEMENT_IN_COLLECTION;
  }
}
