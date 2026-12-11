package Chap12.p28;

public interface A {
	//멤변(정상수:명시적초기값)
	public static final int A_DATA = 10;
  //생성자 없음(heap 영역 객체 생성 불가)
	
  //멤함(추함, 디폴트 메소드, 정적 메소드)
	//추상메소드
	public abstract void abc();
	
	//디폴트메소드
	default void append() {
		System.out.printf("default 함수입니다 \n");
	}
	//정적메소드
	public static void staticAbc() {
		System.out.printf("인터페이스의 정적메소드 함수입니다 \n");
	}
	
}
