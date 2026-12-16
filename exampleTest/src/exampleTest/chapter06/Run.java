package exampleTest.chapter06;

public class Run {

	public static void main(String[] args) {
		Product product = new Product();
		
		product.setProductName("아이폰");
		product.setPrice(1000000);
		product.setBrand("애플");
		
		product.information();
	}

}
