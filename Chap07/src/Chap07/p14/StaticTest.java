package Chap07.p14;

//실행클래스
public class StaticTest {
	// 인스턴스 멤버변수
	int no = 10;

	// 정적멤버함수(main) : StaticTest 클래스가 객체가 되지 않아도 사용가능
	// 정적멤버함수는 인스턴스 멤버변수/함수를 절대로 못 부름
	public static void main(String[] args) {
//		System.out.printf("인스턴스멤버변수 no = %d \n",no);
		// printArray();
		int[] array = new int[] { 10, 20, 30 };
		staticPrintArray(array);
		staticModifyArray(array);
		System.out.printf("%s\n", "*".repeat(30));
		staticPrintArray(array);
	}

	// 배열값에 * 2저장
	public static void staticModifyArray(int[] array) {
		array[0] = array[0] * 2;
		array[1] = array[1] * 2;
		array[2] = array[2] * 2;
	}

	// 정적멤버함수
	public static void staticPrintArray(int[] array) {
		System.out.printf("정적멤버함수 staticPrintArray() \n");
		for (int i = 0; i < array.length; i++) {
			System.out.printf("array[%d] = %d \n", i, array[i]);
		}
	}

	// 인스턴스멤버함수(StaticTest 클래스가 new 했을 때 heap 영역에 등록돼서 사용가능)
	public void printArray() {
		System.out.printf("인스턴스멤버함수 printArray()");
	}

}
