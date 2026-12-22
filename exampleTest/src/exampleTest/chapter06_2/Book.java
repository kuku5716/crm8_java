package exampleTest.chapter06_2;

import java.util.Objects;

public class Book implements Comparable<Book>{
	private String title;
	private String publisher;
	private String author;
	private int price;
	private double discountRate;
	
	public Book() {
		this(null, null, null, 0, 0);
	}

	public Book(String title, String publisher, String author) {
		this(title, publisher, author, 0, 0);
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
		System.out.printf("도서명 : %s 저자명 : %s 출판사 : %s 가격 : %d 할인율 : %.2f", getTitle(), getAuthor(), getPublisher(), getPrice(), getDiscountRate());
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(title);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Book)) {
			return false;
		}
		Book book = (Book) obj;
		return this.title == book.title;
		
	}

	@Override
	public int compareTo(Book book) {
		return this.title.compareTo(book.title);
	}
	
	
}
