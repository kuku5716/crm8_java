package Chap05.p14;

import java.util.Arrays;

public class arrayType {

	public static void main(String[] args) {
		// 정수형 배열 객체 타입 선언, 정수형 배열 객체를 만들어서 주소값을 저장
		int[] intArr = new int[] {3,4,5};
		int[] intArr2 = intArr;
		
		intArr2[0] = 30;
		for (int i = 0; i < intArr.length; i++) {
			System.out.printf("intArr[%d] = %d \n",i, intArr[i]);
		}
		for (int i = 0; i < intArr2.length; i++) {
			System.out.printf("intArr[%d] = %d \n",i, intArr2[i]);
		}
		
		//Arrays,toString(1차원배열)
		String data = "";
		for (int i = 0; i < intArr.length; i++) {
			if (i == 0) {
				data = data + intArr[i];				
			} else {
				data = data + "," + intArr[i];
			}
		}
		System.out.printf("[%s] \n",data);
		
		System.out.printf("%s\n", Arrays.toString(intArr));

	}


}
