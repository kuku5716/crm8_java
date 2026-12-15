package Chap14.p27;

public class MyRunTimeException extends RuntimeException {
	private String message;
	
	public MyRunTimeException() {
		this(null);
	}

	public MyRunTimeException(String message) {
		super(message);
		this.message = message;
	}
	
}
