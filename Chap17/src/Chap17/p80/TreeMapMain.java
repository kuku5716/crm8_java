package Chap17.p80;

import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.TreeMap;

import Chap17.p47.Student;

public class TreeMapMain {

	public static void main(String[] args) {
	// 1. add :  TreeSet 생성 추가 삽입할 때 Comparable<Student> 
			TreeMap<Student, Integer> tm = new TreeMap<Student, Integer>();
			for (int i = 0; i < 50; i++) {
				int index = (int)(Math.random()*(99-1+1)+1);
				tm.put(new Student(index,"길동"+i), (int)(Math.random()*(100-20+1) + 20)); 
			}
			System.out.println("1.");
			System.out.printf("TreeMap toString : \n%s\n", tm.toString());
			System.out.printf("tm.size(): %s\n", tm.size());
			
			// 2. firstkey() : 정렬에서 가장 처음 객체를 리턴
			System.out.printf("2. tm.firstKey() : %s \n", tm.firstKey());
			
			//3. lastkey() : 정렬에서 가장 마지막 객체 리턴
			System.out.printf("3. tm.lastKey() : %s \n", tm.lastKey());
			
			// 4. lowerKey(E) : 정렬에서 E 객체보다 작은 수들 중 가장 큰 수 
			System.out.printf("4. tm.lower(new Student(50,길동)) :\n%s\n", tm.lowerKey(new Student(50, "길동")));			
			
			// 5. higherKey(E) : 정렬에서 E 객체보다 큰 수들 중 가장 작은 수 
			System.out.printf("5. tm.higherKey(new Student(50,길동)) :\n%s\n", tm.higherKey(new Student(50, "길동")));			
			
			// 6. floorKey(E) : 정렬에서 E 객체보다 같거나 작은 수들 중 가장 큰 수
			System.out.printf("6. tm.floorKey(new Student(50,길동)) :\n%s\n", tm.floorKey(new Student(50, "길동")));			
			
			// 7. ceilingKey(E) : 정렬에서 E 객체보다 같거나 큰 수들 중 가장 작은 수 
			System.out.printf("7. tm.ceilingKey(new Student(50,길동)) :\n%s\n", tm.ceilingKey(new Student(50, "길동")));
			
			// 8. pollFirstEntry() : 정렬에서 가장 작은 객체를 빼서 가져옴
			System.out.println("8.");
			System.out.printf("TreeMap size = %d \n", tm.size());
			Map.Entry<Student, Integer> entry = tm.pollFirstEntry();
			System.out.printf("tm.pollFirstEntry() : %s\n", entry);
			System.out.printf("TreeMap size = %d \n", tm.size());
			
			// 9. pollLastEntry() : 정렬에서 가장 큰 객체를 빼서 가져옴
			System.out.println("9.");
			System.out.printf("TreeMap size = %d \n", tm.size());
			Map.Entry<Student, Integer> entry2 = tm.pollLastEntry();
			System.out.printf("tm.pollLastEntry() : %s\n", entry2);
			System.out.printf("TreeMap size = %d \n", tm.size());
			
			// 10. headMap(E : 큰 값 객체) : 정렬에서 E 객체 중심으로 처음부터 E 객체 이전까지 모두 리턴
			SortedMap<Student, Integer> sortMap = tm.headMap(new Student(50,"길동"));
			System.out.printf("10. tm.headMap(new Student(50,길동)) : \n%s\n", sortMap.toString());
			
			// 11. headMap(E : 큰값 객체, true) : 정렬에서 E객체 중심으로 처음부터 E 객체 이하까지 해당되는 객체 모두 리턴
			SortedMap<Student, Integer> sortMap2 = tm.headMap(new Student(50,"길동"), true);
			System.out.printf("11. tm.headMap(new Student(50,길동), true) : \n%s\n", sortMap2.toString());
			
			// 12. tailMap(E : 작은값 객체) : 정렬에서 E 객체 중심으로 E객체부터 마지막까지 모두 리턴
			SortedMap<Student, Integer> tailMap = tm.tailMap(new Student(50,"길동"));
			System.out.printf("12. tm.tailMap(new Student(50,길동)) : \n%s\n", tailMap.toString());
			
			// 13. tailMap(E : 작은값 객체, false) : 정렬에서 E 객체 중심으로 E객체 초과부터 마지막까지 모두 리턴
			SortedMap<Student, Integer> tailMap2 = tm.tailMap(new Student(50,"길동"), false);
			System.out.printf("13. ts.tailMap(new Student(50,길동), false) : \n%s\n", tailMap2.toString());
			
			// 14. SortedMap<E> subMap(E fromElement, E toElement) 
			SortedMap<Student, Integer> subMap = tm.subMap(new Student(10, "길동"), new Student(50,"길동"));
			System.out.printf("14.\nts.subMap(new Student(10,길동), new Student(50, 길동)) : \n%s\n", subMap.toString());
			
			// 15. SortedMap<E> subMap(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive)  
			SortedMap<Student, Integer> subMap2 = tm.subMap(new Student(10, "길동"), false, new Student(50,"길동"), true);
			System.out.printf("15.\ntm.subMap2(new Student(10,길동), false, new Student(50, 길동), true) : \n%s\n", subMap2.toString());
			
			// 16. NavigableSet<Student> descendingKeySet = tm.descendingKeySet()
			// 현재 정렬된 것을 반대로 정렬(내림차순 -> 오름차순, 오름차순 -> 내림차순)
			NavigableSet<Student> descendingKeySet = tm.descendingKeySet();
			System.out.printf("16. tm.descendingKeySet()\n%s\n", descendingKeySet);
			
			// 17. NavigableMap<Student, Integer> descendingMap = tm.descendingMap()
			// 현재 정렬된 것을 반대로 정렬(내림차순 -> 오름차순, 오름차순 -> 내림차순)
			NavigableMap<Student, Integer> descendingMap = tm.descendingMap();
			System.out.printf("16. tm.descendingMap()\n%s\n", descendingMap);
	}

}
