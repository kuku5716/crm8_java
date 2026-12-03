package Chap02.p15;

public class CharTest {

	public static void main(String[] args) {
		// 전세계 모든 문자를 저장하는 방식(유니코드)
		// 값으로 저장, 10진수로 저장, 16진수 저장, 유니코드 저장
		char charData1 = 'A';
		char charData2 = 65;
		char charData3 = 0x41;
		char charData4 = '\u0284';
		System.out.printf("charData1 = %c \n", charData1);
		System.out.printf("charData2 = %c(%d) \n", charData1, (int)charData2);
		System.out.printf("charData3 = %c(%f) \n", charData3,(double)charData3);
		System.out.printf("charData4 = %c \n", charData4);
		
	}

}
