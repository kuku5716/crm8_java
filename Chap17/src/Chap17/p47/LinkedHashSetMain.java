package Chap17.p47;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetMain {

	public static void main(String[] args) {
		// 1. 삽입 Set 생성 추가 : [가 나 다 라 마 바 사]
		Set<String> al= new LinkedHashSet<String>();
		al.add("가");
		al.add("나");
		al.add("다");
		al.add("라");
		al.add("마");
		al.add("바");
		al.add("사");
		System.out.printf("1. set toString : %s \n", al.toString());
		
		// 2. 제거 : [다 마] 제거
		al.remove("다");
		al.remove("마");
		System.out.printf("2. al.remove() : %s \n", al.toString());
		
		// 3. 추가 : "라" 위치에 "차" 추가 -> set은 인덱스가 없어서 안됨
		al.add("차");
		System.out.printf("3. al.add(\"차\") : %s \n", al.toString());
		
		// 4. 다른 리스트를 현재 리스트에 추가
		// [가, 나, 차, 라, 바, 사] + [카, 타]
		Set<String> al2= new LinkedHashSet<String>();
		al2.add("카");
		al2.add("타");
		al.addAll(al2);
		System.out.printf("4. al.addAll(al2) : %s \n", al.toString());

		// 5. 다른 리스트를 현재 리스트의 2번째 위치에 추가 -> 인덱스가 없어서 불가능
		// + [파 하]
		Set<String> al3= new LinkedHashSet<String>();
		al3.add("파");
		al3.add("하");
		al.addAll(al3);
		System.out.printf("5. al.addAll(al3) : %s \n", al.toString());

		// 6. 변경
		// 2번째 파 -> 아 변경 al.set(1, "아") -> set은 안 되므로 remove 후 add로 해야됨
		al.remove("파");
		al.add("아");
		System.out.printf("6. \"파\" -> \"아\" 변경 : %s \n", al.toString());
		
		//  7. "아" 인덱스 삭제 -> 인덱스가 없어서 Object로만 삭제 가능
		al.remove("카");
		System.out.printf("7. al.remove(\"카\") : %s \n", al.toString());
		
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
		// set은 인덱스가 없기 때문에 반복문을 통해 가져올 방법이 없음
		al.add("가");
		al.add("나");
		al.add("다");
		System.out.print("12. ");
		for (String str : al) {
			System.out.printf("%s ", str );
		}
		System.out.println();
		
		// 12-2. 가 나 다 추가 후 내용 반복 출력
		// set은 인덱스가 없기 때문에 반복문을 통해 가져올 방법이 없음
		// 향상된 for문을 활용해서 가져온다 -> for each문
		Set<String> set = new LinkedHashSet<String>();
		set.add("가");
		set.add("나");
		set.add("다");
		System.out.print("12-2. ");
		for (String str : set) {
			System.out.printf("%s ", str );
		}
		System.out.println();
		
		// 12-3. 가 나 다 추가 후 내용 반복 출력
		// set은 인덱스가 없기 때문에 반복문을 통해 가져올 방법이 없음
		// 향상된 for문 등장 이전 사용했던 방법
		Set<String> set1 = new LinkedHashSet<String>();
		set1.add("가");
		set1.add("나");
		set1.add("다");
		System.out.print("12-3. ");
		// 1) HashSet -> Iterator<T> 변경
		Iterator<String> iterator = set1.iterator();
		// 2) 반복문
		while (iterator.hasNext() == true) {
			String str1 = (String) iterator.next();
			System.out.printf("%s ", str1 );
		}
		System.out.println();
		
		// 13. LinkedHashSet을 배열로 만들고 배열 내용 출력
		Object[] objArr = al.toArray();
		System.out.printf("13. objArr.toString : %s \n", Arrays.toString(objArr));
		
		// 14. 리스트를 배열로 만들고 배열 내용 출력. Object[] 받지 않고 해당 String[]을 받음 
		String[] strArr = al.toArray(new String[0]);
		System.out.printf("14. String[] strArr = al.toArray(new String[0]): %s \n", Arrays.toString(strArr));		
		
		// 15. 리스트를 배열로 만들고 배열 내용 출력. Object[] 받지 않고 해당 String[4]을 받음 
		String[] strArr2 = al.toArray(new String[4]);
		System.out.printf("15. String[] strArr = al.toArray(new String[4]): %s \n", Arrays.toString(strArr2));		
		
		// 배열을 Set로 변경. String[] strArr3 = new String[]{"다", "라", "바"} -> list<String>
		// 정적리스트 : 삭제와 추가 불가능, 수정 가능
		// Set은 asList 불가능
//		String[] strArr3 = new String[]{"다", "라", "바"};
//		List<String> al4 = Arrays.asList(strArr3);
//		System.out.printf("16. List<String> al4 = Arrays.asList(strArr3) : %s \n", al4.toString());
		
		// 16. 배열을 Set로 변경. String[] strArr4 = new String[]{"다", "라", "바"} -> list<String>
		// 정적리스트 : 삭제와 추가 불가능, 수정 가능 -> 이 모든 명령을 진행하려고 할 때
		// [사] 추가, [다] 삭제
		String[] strArr4 = new String[]{"다", "라", "바"};
		Set<String> al5 = new LinkedHashSet<String> (Arrays.asList(strArr4));
		al5.add("사");
		al5.remove("다");
		System.out.printf("16. LinkedHashSet<String> (Arrays.asList(strArr4)) : %s \n", al5.toString());
		
		// 17. Set 내용 중에 원하는 객체가 있는지 체크하는 함수
		// contains(Object obj)
		// a15 [바, 라, 사]
		System.out.println("17. ");
		System.out.printf("al5[바, 라, 사], al5.contains(바) = %s \n", al5.contains("바"));
		System.out.printf("al5[바, 라, 사], al5.contains(가) = %s \n", al5.contains("가"));

		// 18. new String("가"), new String("나"), new String("다") 추가
		Set<String> set2 = new LinkedHashSet<String>();
		set2.add(new String("가"));
		set2.add(new String("나"));
		set2.add(new String("다"));
		set2.add(new String("가"));
		System.out.printf("18. set toString : %s \n", set2.toString());
		
		Set<Student> set3 = new LinkedHashSet<Student>();
		set3.add(new Student(1, "홍길동"));
		set3.add(new Student(2, "구길동"));
		set3.add(new Student(3, "저길동"));
		set3.add(new Student(1, "홍길동"));
		System.out.printf("18-2. set toString : %s \n", set3.toString());
		
	}

}
