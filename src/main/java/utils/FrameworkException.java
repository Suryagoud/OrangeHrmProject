package utils;

/**
 * FrameworkException - Custom exception for framework-specific failures
 */
public class FrameworkException extends RuntimeException{
	
	public FrameworkException(String message) {
		super(message);
	}
	
	FrameworkException(String message, Throwable cause){
		super(message, cause);
	}
}
