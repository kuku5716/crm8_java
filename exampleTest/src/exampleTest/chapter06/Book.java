package exampleTest.chapter06;

public class Book {
	private String title; // 제목
	private String publisher; // 출판사
	private String author; // 저자
	private int price; // 가격
	private double discountRate; // 할인율
	
	public Book() {
		// TODO Auto-generated constructor stub
	}
	
	public Book(String title, String publisher, String author) {
		super();
//		this(title, publisher, author, 1, 1);
	}

	public Book(String title, String publisher, String author, int price, double discountRate) {
		super();
		this.title = title;
		this.publisher = publisher;
		this.author = author;
		this.price = price;
		this.discountRate = discountRate;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getPublisher() {
		return publisher;
	}

	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public double getDiscountRate() {
		return discountRate;
	}

	public void setDiscountRate(double discountRate) {
		this.discountRate = discountRate;
	}

	public void inform() {
		
	}
	
	
}
