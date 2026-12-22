package Chap17.p80;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MapMain {

	public static void main(String[] args) {
		// List(ArrayList, LinkedList, Vector)
		// 1. 삽입 : HashMap<K, V> 생성 추가 : [1,가나다] [2,나다라] [3,다라마]
		Map<Integer, String> map = new HashMap<Integer, String>();
		map.put(1, ("가나다"));
		map.put(2, ("나다라"));
		map.put(3, ("다라마"));
		System.out.printf("1. map toString: %s \n", map.toString());
		// 2. 다른 리스트를 현재 리스트에 추가
		Map<Integer, String> map2 = new HashMap<Integer, String>();
		map2.put(4, "라마바");
		map2.put(3, "마바사");
		map.putAll(map2);
		System.out.printf("2. map.putAll(map2) : %s \n", map.toString());

	  // 3. 변경 
		// 2=나다라 -> 2=사아자
		map.replace(2, "사아자");
		System.out.printf("3. map.replace(2,사아자) : %s \n", map.toString());
		
		// 4. 변경 
		// 2=사아자 -> 2=아자차
		map.replace(3, "마바사","아자차");
		System.out.printf("4. map.replace(3,마바사,아자차) : %s \n", map.toString());
		
		// 5. 선택 내용 가져오기 -> key 3 
		String value = map.get(3);
		System.out.printf("5. String value = map.get(3) : %s \n", value);
		
		// 6. 선택 내용 가져오기(반복문 이용)
		// 1) key -> keySet으로 가져와서 Set으로 변경
		Set<Integer> set = map.keySet();
		// 2) 향상된 for문으로 값 출력
		System.out.println("6. ");
		for (Integer key : set) {
			String value2 = map.get(key); 
			System.out.printf("{%d=%s}", key, value2);
		}
	  System.out.println(); 
	  
	  // 7. containsKey(K) 체크하는 함수 -> containsValue(V)
	  // 해당 map에 3번 key 객체가 존재하는지 / "마바사" value 객체가 존재하는지
	  System.out.println("7."); 
	  System.out.printf("map.containsKey(3) : %b \n", map.containsKey(3));
	  System.out.printf("map.containsValue(마바사) : %b \n", map.containsValue("마바사"));
	  
	  // 8. Map에서 key 객체를 keySet()을 활용해서 Set로 변경
	  Set<Integer> set2 = map.keySet();
	  System.out.printf("8. Set<Integer> set2 = map.keySet() : %s \n", set2.toString());
	  
	  // 9. Map에서 key 객체와 value객체를 한 쌍(Map.Entry)으로 가져와서 Set에 저장
	  Set<Map.Entry<Integer, String>> set3 = map.entrySet();
	  System.out.printf("9. Set<Map.Entry<Integer, String>> set3 = map.entrySet() : %s \n", set3.toString());
	  
	  // 10. 사이즈를 체크한다.
	  System.out.printf("10. map.size() : %d \n", map.size());
	  
	  // 11. 제거 -> key 객체 2 제거
	  map.remove(2);
	  System.out.printf("11. map.remove(2) : %s \n", map.toString());
	  
	  // 12. 제거 -> key 객체, value 객체 기준으로 3 제거
	  map.remove(3,"아자차");
	  System.out.printf("12. map.remove(3,아자차) : %s \n", map.toString());
	  
	  // 13. 전체 제거
	  map.clear();
	  System.out.printf("13. map.clear() : %s \n", map.toString());
	  
	  // 14. isEmpty()
	  System.out.printf("14. map.isEmpty() : %b \n", map.isEmpty());
	  
	  // 15. Map<key, value> -> keySet() -> Set<key> -> toArray() -> Object[] / Integer[]
	  // 1) keySet을 이용해서 Set으로 변경
		map.put(1, ("가나다"));
		map.put(2, ("나다라"));
		map.put(3, ("다라마"));
		Set<Integer> set5 = map.keySet();
		// 2) Set에서 toArray(new Integer[0])
		Integer[] intArray = set5.toArray(new Integer[0]);
		// 3) 배열 출력
		System.out.println("15.");
		System.out.printf("set5.toArray(new Integer[0]) : %s \n", Arrays.toString(intArray));
		// 4) key 객체를 이용해서 value 값을 출력
	  for (int i = 0; i < intArray.length; i++) {
			Integer key = intArray[i];
			String value2 = map.get(key);
			System.out.printf("{%d=%s} ", key, value2);
		}
	}

}
