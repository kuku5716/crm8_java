package exampleTest.chapter06;

public class Run2 {

	public static void main(String[] args) {
		Book book = new Book();
		book.setTitle("객체지향의 사실과 오해");
		book.setAuthor("조영호");
		book.setPublisher("위키북스");
		book.setPrice(25000);
		book.setDiscountRate(0.1);
		
		book.inform();
		
	}

}
