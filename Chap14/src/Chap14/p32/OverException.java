package Chap14.p32;

//점수가 100 초과 시 예외 발생시키는 클래스
public class OverException extends Exception{
	public OverException() {
		this(null);
	}

	public OverException(String message) {
		super(message);
	}
	
}
