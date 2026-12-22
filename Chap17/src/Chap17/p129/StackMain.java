package Chap17.p129;

import java.util.Stack;

public class StackMain {

	public static void main(String[] args) {
		// Stack collection framework
		Stack<Student> stack = new Stack<Student>();
		
		// 1. push : 객체 추가 
		stack.push(new Student(1,"홍길동"));
		stack.push(new Student(2,"저길동"));
		stack.push(new Student(3,"구길동"));
		stack.push(new Student(4,"마길동"));
		System.out.printf("Stack<Student> stack : %s \n", stack.toString());
		
		// 2. peek : 제일 위에 있는 객체 보기
		System.out.printf("stack.peek() : %s \n", stack.peek());
		System.out.printf("stack.size() : %s \n", stack.size());
		
		// 3. search : 검색  
		System.out.printf("stack.search(2, 저길동) : %s \n", stack.search(new Student(2,"저길동")));
		System.out.printf("stack.search(2, 저길동) : %s \n", stack.search(new Student(4,"마길동")));
		System.out.printf("stack.search(2, 저길동) : %s \n", stack.search(new Student(5,"마길동")));
		
		// 4. pop : 제일 위에 있는 객체 꺼내기
		System.out.printf("stack.pop() : %s \n", stack.pop());
		System.out.printf("stack.size() : %s \n", stack.size());
		System.out.printf("Stack<Student> stack : %s \n", stack.toString());
		
		// 5. empty : 스택에 객체가 있는지 체크
		System.out.printf("stack.empty() : %s \n", stack.empty());
	}

}
