package Chap17.p47;

import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.TreeSet;


public class TreeSetMain {

	public static void main(String[] args) {
		// 1. add :  TreeSet 생성 추가 삽입할 때 Comparable<Student> 
		TreeSet<Student> ts= new TreeSet<Student>();
		for (int i = 0; i < 50; i++) {
			int index = (int)(Math.random()*(99-1+1)+1);
			System.out.printf("%3d", index);
			ts.add(new Student(index,"길동" + index));
		}
		
		System.out.printf("\n1. TreeSet toString : %s \n", ts.toString());
		
		// 2. first() : 정렬에서 가장 처음 객체를 리턴
		System.out.printf("2. ts.first() : %s \n", ts.first());
		
		//3. last() : 정렬에서 가장 마지막 객체 리턴
		System.out.printf("3. ts.last() : %s \n", ts.last());
		
		// 4. lower(E) : 정렬에서 E 객체보다 작은 수들 중 가장 큰 수 
		System.out.printf("4. ts.lower(new Student(50,길동)) :\n%s\n", ts.lower(new Student(50, "길동")));			
		
		// 5. higher(E) : 정렬에서 E 객체보다 큰 수들 중 가장 작은 수 
		System.out.printf("5. ts.higher(new Student(50,길동)) :\n%s\n", ts.higher(new Student(50, "길동")));			
		
		// 6. floor(E) : 정렬에서 E 객체보다 같거나 작은 수들 중 가장 큰 수
		System.out.printf("6. ts.floor(new Student(50,길동)) :\n%s\n", ts.floor(new Student(50, "길동")));			
		
		// 7. ceiling(E) : 정렬에서 E 객체보다 같거나 큰 수들 중 가장 작은 수 
		System.out.printf("7. ts.ceiling(new Student(50,길동)) :\n%s\n", ts.ceiling(new Student(50, "길동")));
		
		// 8. pollFirst() : 정렬에서 가장 작은 객체를 빼서 가져옴
		System.out.println("8.");
		System.out.printf("TreeSet size = %d \n", ts.size());
		Student stu = ts.pollFirst();
		System.out.printf("ts.pollFirst() :\n%s\n", stu);
		System.out.printf("TreeSet size = %d \n", ts.size());
		
		// 9. pollLast() : 정렬에서 가장 큰 객체를 빼서 가져옴
		System.out.println("9.");
		System.out.printf("TreeSet size = %d \n", ts.size());
		Student stu2 = ts.pollLast();
		System.out.printf("ts.pollLast() :\n%s\n", stu2);
		System.out.printf("TreeSet size = %d \n", ts.size());
		
		// 10. headSet(E : 큰 값 객체) : 정렬에서 E 객체 중심으로 처음부터 E 객체 이전까지 모두 리턴
		SortedSet<Student> sortSet = ts.headSet(new Student(50,"길동"));
		System.out.printf("10. ts.headSet(new Student(50,길동)) : \n%s\n", sortSet.toString());
		
		// 11. headSet(E : 큰값 객체, true) : 정렬에서 E객체 중심으로 처음부터 E 객체 이하까지 해당되는 객체 모두 리턴
		NavigableSet<Student> navigableSet = ts.headSet(new Student(50,"길동"), true);
		System.out.printf("11. ts.headSet(new Student(50,길동), true) : \n%s\n", navigableSet.toString());
		
		// 12. tailSet(E : 작은값 객체) : 정렬에서 E 객체 중심으로 E객체부터 마지막까지 모두 리턴
		SortedSet<Student> tailSet = ts.tailSet(new Student(50,"길동"));
		System.out.printf("12. ts.tailSet(new Student(50,길동)) : \n%s\n", tailSet.toString());
		
		// 13. tailSet(E : 작은값 객체, false) : 정렬에서 E 객체 중심으로 E객체 초과부터 마지막까지 모두 리턴
		SortedSet<Student> tailSet2 = ts.tailSet(new Student(50,"길동"), false);
		System.out.printf("13. ts.tailSet(new Student(50,길동), false) : \n%s\n", tailSet2.toString());
		
		// 14. SortedSet<E> subSet(E fromElement, E toElement) 
		SortedSet<Student> subSet = ts.subSet(new Student(10, "길동"), new Student(50,"길동"));
		System.out.printf("14.\nts.subSet(new Student(10,길동), new Student(50, 길동)) : \n%s\n", subSet.toString());
		
		// 15. SortedSet<E> subSet(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive)  
		SortedSet<Student> subSet2 = ts.subSet(new Student(10, "길동"), false, new Student(50,"길동"), true);
		System.out.printf("15.\nts.subSet2(new Student(10,길동), false, new Student(50, 길동), true) : \n%s\n", subSet2.toString());
		
		// 16. NavigableSet<Student> descendingSet = ts.descendingSet()
		// 현재 정렬된 것을 반대로 정렬(내림차순 -> 오름차순, 오름차순 -> 내림차순)
		NavigableSet<Student> descendingSet = ts.descendingSet();
		System.out.printf("16. ts.descendingSet()\n%s\n", descendingSet);
		
		
	}

}
