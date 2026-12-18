package Chap17.p02;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Vector;

public class VectorMain {

	public static void main(String[] args) {
		// List(ArrayList, LinkedList, Vector)
		// 1. ArrayList 생성 추가 : [가 나 다 라 마 바 사]
		List<String> al= new Vector<String>();
		al.add("가");
		al.add("나");
		al.add("다");
		al.add("라");
		al.add("마");
		al.add("바");
		al.add("사");
		System.out.printf("1. ArrayList<String> al= new ArrayList<String>(); : %s \n", al.toString());
		
		// 2. 제거 : [다 마] 제거
		al.remove("다");
		al.remove("마");
		System.out.printf("2. ArrayList<String> al= new ArrayList<String>(); : %s \n", al.toString());
		
		// 3. 추가 : "라" 위치에 "차" 추가
		al.add(2, "차");
		System.out.printf("3. ArrayList<String> al= new ArrayList<String>(); : %s \n", al.toString());
		
		// 4. 다른 리스트를 현재 리스트에 추가
		// [가, 나, 차, 라, 바, 사] + [카, 타]
		Vector<String> al2= new Vector<String>();
		al2.add("카");
		al2.add("타");
		al.addAll(al2);
		System.out.printf("4. al.addAll(al2) : %s \n", al.toString());
		
		// 5. 다른 리스트를 현재 리스트의 2번째 위치에 추가
		// + [파 하]
		Vector<String> al3= new Vector<String>();
		al3.add("파");
		al3.add("하");
		al.addAll(1,al3);
		System.out.printf("5. al.addAll(1, al3) : %s \n", al.toString());
		
		// 6. 변경
		// 2번째 파 -> 아 변경
		al.set(1, "아");
		System.out.printf("6. al.set(1, '아') : %s \n", al.toString());
		
		//  7. "아" 인덱스 삭제
		al.remove(1);
		System.out.printf("7. al.remove(1) : %s \n", al.toString());
		
		// 8. "카" Object 삭제
		al.remove("카");
		System.out.printf("8. al.remove(\"카\") : %s \n", al.toString());
		
		// 9. 모두 삭제
		al.clear();
		System.out.printf("9. al.clear() : %s \n", al.toString());
		
		// 10. 내용이 없는지 확인
		System.out.printf("10. al.isEmpty() %s \n", al.isEmpty());
		
		// 11. 사이즈 체크
		System.out.printf("11. al.size() %s \n", al.size());		
		
		// 12. 가 나 다 추가 후 내용 반복 출력
		al.add("가");
		al.add("나");
		al.add("다");
		System.out.print("12. ");
		for (int i = 0; i < al.size(); i++) {
			System.out.printf("%s ", al.get(i));
		}
		System.out.println();
		
		// 13. 리스트를 배열로 만들고 배열 내용 출력
		Object[] objArr = al.toArray();
		System.out.printf("13. Object[] objArr = al.toArray() : %s \n", Arrays.toString(objArr));
		
		// 14. 리스트를 배열로 만들고 배열 내용 출력. Object[] 받지 않고 해당 String[]을 받음 
		String[] strArr = al.toArray(new String[0]);
		System.out.printf("14. String[] strArr = al.toArray(new String[0]) : %s \n", Arrays.toString(strArr));		
		
		// 15. 리스트를 배열로 만들고 배열 내용 출력. Object[] 받지 않고 해당 String[4]을 받음 
		String[] strArr2 = al.toArray(new String[4]);
		System.out.printf("15. String[] strArr = al.toArray(new String[4]): %s \n", Arrays.toString(strArr2));		
		
		// 16. 배열을 리스트로 변경. String[] strArr3 = new String[]{"다", "라", "바"} -> list<String>
		// 정적리스트 : 삭제와 추가 불가능, 수정 가능
		String[] strArr3 = new String[]{"다", "라", "바"};
		List<String> al4 = Arrays.asList(strArr3);
		System.out.printf("16. List<String> al4 = Arrays.asList(strArr3) : %s \n", al4.toString());
		
		// 17. 배열을 리스트로 변경. String[] strArr4 = new String[]{"다", "라", "바"} -> list<String>
		// 정적리스트 : 삭제와 추가 불가능, 수정 가능 -> 이 모든 명령을 진행하려고 할 때
		// [사] 추가, [다] 삭제
		String[] strArr4 = new String[]{"다", "라", "바"};
		Vector<String> al5 = new Vector<String> (Arrays.asList(strArr4));
		al5.add("사");
		al5.remove("다");
		System.out.printf("17. ArrayList<String> al5 = new ArrayList<String> (Arrays.asList(strArr4)) : %s", al5.toString());
	}

}
