package Chap05.p40;

public class StringLibraryTest {

	public static void main(String[] args) {
		// 문자열.length() : 문자열길이
		System.out.println("1. length");
		String str1 = new String("Hello java!");
		System.out.printf("new String(\"Hello java!\") 문자열 길이 = %d \n", str1.length());
		
		//2. charAt(숫자) : 해당되는 위치(숫자)의 값을 문자로 리턴
		System.out.println("\n2. charAT(숫자)");
		String str2 = new String("Hello java!");
		char charData = str2.charAt(0);
		System.out.printf("str2.charAt(0) = %c \n", charData);
		
		//indexOf('문자') 해당되는 문자의 위치값을 정수형으로 리턴
		System.out.println("\n3. indexOf(문자)");
		String str3 = new String("Hello java!");
		int index = str3.indexOf("a");
		System.out.printf("str3.indexOf(\"a\") = %d \n", index);
		
		//lastIndexOf('문자'): 해당되는 문자의 위치값을 뒤에서부터 찾아서 정수형으로 리턴
		System.out.println("\n4. lastIndexOf(문자)");
		String str4 = new String("Hello java!");
		int index2 = str4.lastIndexOf("a");
		System.out.printf("str4.lastIndexOf(\"a\") = %d \n", index2);
		
		//String.valueOf(숫자) => "3.4" 문자열 타입으로 변경해서 리턴
		System.out.println("\n5. String.valutOf(숫자)");
		String str5 = String.valueOf(2.3);
		System.out.printf("String.valueOf(2.3) = %s \n", str5);
		
		//문자열.concat(문자열) 문자열끼리 서로 합쳐서 리턴
		System.out.println("\n6. 문자열.concat(문자열)");
		String str6 = new String("abc");
		String str7 = new String("def");
		String str8 = str6.concat(str7);
		System.out.printf("str.concat(str7) = %s \n", str8);
		
		//문자열.getBytes() : 문자열을 byte[]로 변환
		System.out.println("\n7. 문자열.getBytes()");
		String str9 = new String("Hello java!");
		byte[] byteArray = str9.getBytes();
		for (int i = 0; i < byteArray.length; i++) {
			System.out.printf("%5d",byteArray[i]);
		}
		
		// 문자열.toCharArray() : 문자열을 char[]로 변환
		System.out.println("\n8. 문자열.toCharArray()");
		String str10 = new String("Hello java!");
		char[] charArray = str10.toCharArray();
		System.out.println();
		for (int i = 0; i < charArray.length; i++) {
			System.out.printf("%5c \n", charArray[i]);
		}
		
		// 문자열.toLowerCase(), 문자열.toUpperCase() 문자열을 모두 대/소문자 변환
		System.out.println("\n9. 문자열.toLowerCase(), 문자열.toUpperCase()");
		String str11 = new String("Hello java!");
		System.out.printf("소문자 %s \n", str11.toLowerCase());
		System.out.printf("대문자 %s \n", str11.toUpperCase());
		
		// replace(oldChar, newChar) 문자열 대체
		System.out.println("\n10. replace(oldChar, newChar)");
		String str12 = new String("Hello java!");
		String str13 = str12.replace("java", "html");
		System.out.printf("str12.replace(\"java\", \"html\") = %s \n", str13);
		
		//substring(beginIndex, endIndex) : 문자열을 시작위치 끝위치까지 잘라서 문자열로 리턴
		System.out.println("\n11. substring(숫자1, 숫자2");
		String str14 = new String("Hello java!");
		String str15 = str14.substring(6, 9);
		System.out.printf("str14.substring(6, 9) = %s \n", str15);
		
		// 문자열.split(구분자) 문자열을 구분자로 분리해서 배열로
		System.out.println("\n12. 문자열.split(구분자)");
		String str16 = new String("Great/work/today !");
		String[] strArray = str16.split(",| |/");
		for (int i = 0; i < strArray.length; i++) {
			System.out.printf("strArray[%d] = %s \n", i, strArray[i]);
		}
		
		// 문자열.trim : 앞뒤에 빈공간이 있으면 삭제하는 기능
		System.out.println("\n13. 문자열.trim()");
		String str17 = new String("	Hello		LDJ	");
		System.out.printf("**%s** \n", str17);
		System.out.printf("**%s** \n", str17.trim());
		
		// 객체(문자열) 비교 시 '==' 사용불가. 문자열1.equals(문자열2)로 시도
		System.out.println("\n14. 문자열1.equals(문자열2)");
		String str18 = new String("Java");
		String str19 = new String("Java");
		String str20 = "Java";
		String str21 = "Java";
		
		System.out.printf("str18 == str19 결과 -> %b \n",str18 == str19);
		System.out.printf("str18 == str19 결과 -> %b \n",str20 == str21);
		System.out.printf("str18 == str19 내용 비교 결과 -> %b \n",str18.equals(str19));
		System.out.printf("str18 == str19 내용 비교 결과 -> %b \n",str20.equals(str21));
		System.out.printf("str18 == str19 내용 비교 결과 -> %b \n",str18.equals(str20));
		
		// equalsIgnoreCase : 서로 다른 문자열을 대소문자 상관없이 비교
		System.out.println("\n15. 문자열1.equalsIgnoreCase(문자열2)");
		String str22 = new String("Java");
		String str23 = new String("java");
		System.out.printf("str22와 str23 비교 결과 -> %b \n",str22.equals(str23));
		System.out.printf("str22와 str23 단순 비교 결과 -> %b \n",str22.equalsIgnoreCase(str23));
	}

}
