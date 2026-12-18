package Chap17.p02;

import java.util.ArrayList;
import java.util.LinkedList;

public class ArrayListLinkedListCompareMain {

	public static void main(String[] args) {
		// ArrayList와 LinkedList 삽입 속도차이
		ArrayList<Integer> al = new ArrayList<Integer>();
		LinkedList<Integer> ll = new LinkedList<Integer>();
		
		// ArrayList의 속도 체크(나노초)
		long startTime = System.nanoTime();
		for (int i = 0; i < 10_000; i++) {
			al.add(0, new Integer(i));
		}
		
		long stopTime = System.nanoTime();
		System.out.printf("ArrayList 소요시간 = %d \n", stopTime - startTime);
		
		// LinkedList 속도 체크(나노초)
		startTime = System.nanoTime();
		for (int i = 0; i < 10_000; i++) {
			ll.add(0, new Integer(i));
		}
		
		stopTime = System.nanoTime();
		System.out.printf("LinkedList 소요시간 = %d \n", stopTime - startTime);
		
		//****************************************************************************************************************
		// ArrayList의 검색시간 체크(나노초)
		startTime = System.nanoTime();
		for (int i = 0; i < al.size(); i++) {
			Integer value = al.get(i);
		}
		
		stopTime = System.nanoTime();
		System.out.printf("ArrayList 검색 소요시간 = %d \n", stopTime - startTime);
		
		// LinkedList 검색시간 체크(나노초)
		startTime = System.nanoTime();
		for (int i = 0; i < ll.size(); i++) {
			Integer value = ll.get(i);
		}
		
		stopTime = System.nanoTime();
		System.out.printf("LinkedList 검색 소요시간 = %d \n", stopTime - startTime);
		
		//****************************************************************************************************************
		// ArrayList의 삭제시간 체크(나노초)
		startTime = System.nanoTime();
		for (int i = 0; i < al.size(); i++) {
			al.remove(0);
		}
		
		stopTime = System.nanoTime();
		System.out.printf("ArrayList 삭제 소요시간 = %d \n", stopTime - startTime);
		
		// LinkedList 삭제시간 체크(나노초)
		startTime = System.nanoTime();
		for (int i = 0; i < ll.size(); i++) {
			ll.remove(0);
		}
		
		stopTime = System.nanoTime();
		System.out.printf("LinkedList 삭제 소요시간 = %d \n", stopTime - startTime);
		
		
	}

}
