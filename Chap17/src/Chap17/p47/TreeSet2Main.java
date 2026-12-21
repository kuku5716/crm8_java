package Chap17.p47;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class TreeSet2Main {

	public static void main(String[] args) {
		// 1. 삽입 Set 생성 추가 : [가 나 다 라]
		Set<Student> al= new TreeSet<Student>();
		al.add(new Student(1,"가"));
		al.add(new Student(2,"나"));
		al.add(new Student(3,"다"));
		al.add(new Student(4,"라"));
		System.out.printf("1. TreeSet<Student>() : \n%s\n", al.toString());
		
		// 2. 제거 : [나] 제거
		al.remove(new Student(2, "나"));
		System.out.printf("2. al.remove(new Student(2,나)) : \n%s\n", al.toString());
		
		// 3. 추가 : "라" 위치에 "차" 추가 -> set은 인덱스가 없어서 안됨
		al.add(new Student(2, "나"));
		al.add(new Student(5, "라"));
		al.add(new Student(0, "가"));
		System.out.printf("3. al.add() : \n%s\n", al.toString());
		
		// 4. 다른 리스트를 현재 리스트에 추가
		// [가, 나, 차, 라, 바, 사] + [카, 타]
		Set<Student> al2= new TreeSet<Student>();
		al2.add(new Student(6,"카"));
		al2.add(new Student(6,"타"));
		al.addAll(al2);
		System.out.printf("4. al.addAll(al2) : \n%s\n", al.toString());

		// 5. 모두 삭제
		al.clear();
		System.out.printf("5. al.clear() : %s \n", al.toString());
		
		// 6. 내용이 없는지 확인
		System.out.printf("6. al.isEmpty() : %s \n", al.isEmpty());
		
		// 7. 사이즈 체크
		System.out.printf("7. al.size() : %s \n", al.size());		
		
		// 8. 가 나 다 추가 후 내용 반복 출력
		// set은 인덱스가 없기 때문에 반복문을 통해 가져올 방법이 없음
		al.add(new Student(1,"가"));
		al.add(new Student(2,"나"));
		al.add(new Student(3,"다"));
		al.add(new Student(4,"라"));
		System.out.print("8. ");
		for (Student student : al) {
			System.out.printf("%s ", student.toString());
		}
		System.out.println();
		
		// 9-2. 가 나 다 추가 후 내용 반복 출력
		// set는 인덱스가 없기 때문에 반복문을 통해 가져올 방법이 없음
		// 향상된 for문을 활용해서 가져온다 -> for each문
		Iterator<Student> iterator = al.iterator();
		System.out.print("9-2. ");
		while(iterator.hasNext() == true) {
			Student student = (Student)iterator.next();
			System.out.printf("%s", student);
		}
		System.out.println();
		
		// 10. TreeSet을 배열로 만들고 배열 내용 출력
		Object[] objArr = al.toArray();
		System.out.printf("10. Object[] objArr = al.toArray(); : %s \n", Arrays.toString(objArr));
		
		// 11. TreeSet를 배열로 만들고 배열 내용 출력. Object[] 받지 않고 해당 String[]을 받음 
		Student[] stuArr = al.toArray(new Student[0]);
		System.out.printf("11.\nStudent[] strArr = al.toArray(new Student[0]) : \n%s \n", Arrays.toString(stuArr));		
		// create 불가능
		//stuArr[4] = new Student(5, "마"); -> java.lang.ArrayIndexOutOfBoundsException 발생
		System.out.printf("stuArr.length = %d\n",stuArr.length);
		// update [2, 나] -> [2, 바] 변경
		stuArr[1].setName("바");
		System.out.printf("update : %s \n", Arrays.toString(stuArr));
		
		// read : 하나씩 읽기 -> 향상된 반복문 이용
		System.out.printf("read : ");
		for (Student student : stuArr) {
			System.out.printf("%s", student.toString());
		}
		System.out.println();
		System.out.printf("read : ");
		for (int i = 0; i < stuArr.length; i++) {
			System.out.printf("%s", stuArr[i].toString());
		}
		System.out.println();
		// delete -> 삭제는 안 되지만 해당 위치에 null 입력 시 삭제기능 표현 가능
		// [2, 나] 삭제
		stuArr[1] = null;
		System.out.printf("delete : ");
		for (Student student : stuArr) {
			if (student == null) {
				System.out.printf("[null]");
			} else {
				System.out.printf("%s", student.toString());
			}
		}
		System.out.println();		
		// 12. TreeSet를 배열로 만들고 배열 내용 출력. Object[] 받지 않고 해당 String[4]을 받음 
		Student[] stuArr2 = al.toArray(new Student[5]);
		System.out.printf("12. Student[] stuArr2 = al.toArray(new Student[5]) : \n%s \n", Arrays.toString(stuArr2));		
		
		// 13. 배열을 TreeSet로 변경. 
		// 배열 속에 null 값 존재 시 TreeSet 변경 시 오류 발생
		//Set<Student> al5 = new TreeSet<Student> (Arrays.asList(stuArr2));
		Set<Student> al6 = new TreeSet<Student>();
		for (Student student : stuArr2) {
			if (student == null) {
				continue;
			}
			al6.add(student);
		}
		System.out.printf("13-1 :\nnew TreeSet<Student>(Arrays.asList(stuArr2)): \n%s\n", al6.toString());
		al6.add(new Student(5, "사"));
		al6.remove(new Student(4, "라"));
		System.out.printf("13-2 :\nadd, remove : \n%s\n", al6.toString());
		// 14. Set 내용 중에 원하는 객체가 있는지 체크하는 함수
		// contains(Object obj)
		// al6 [1, 가],[2, 바], [3, 다], [5, 사]
		System.out.println("14. :");
		System.out.printf("al6.contains(바) = %s \n", al6.contains(new Student(2,"바")));
		System.out.printf("al6.contains(가) = %s \n", al6.contains(new Student(6,"가")));
	}

}
