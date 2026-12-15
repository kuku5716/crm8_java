package Chap14.p27;

public class MyExceptionMain {

	public static void main(String[] args) {
		A a = new A(10);
		
		try {
			a.abc(150);
		} catch (MyException e) {
			System.out.printf("MyException %s \n",e.getMessage());
			e.printStackTrace();
			System.out.printf("MyException %s \n",e.toString());
		} catch (Exception e) {
			System.out.printf("예외처리발생 %s \n",e.toString());
		}

	}

}
