package exampleTest.chapter06_1;

import java.util.Objects;

public class Product implements Comparable<Product> {
	private String productName;
	private int productNo;
	private int price;
	private String brand;
	
	public Product() {
		this(null, 0, 0, null);
	}

	public Product(String productName, int productNo, int price, String brand) {
		super();
		this.productName = productName;
		this.productNo = productNo;
		this.price = price;
		this.brand = brand;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}
	
	public int getProductNo() {
		return productNo;
	}

	public void setProductNo(int productNo) {
		this.productNo = productNo;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(productNo));
	}
	
	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Product)) {
			return false;
		}
		Product product = (Product) obj;
		return this.productNo == product.productNo;
	}
	
	public void information() {
		System.out.printf("%s / %d / %d / %s", getProductName(), getProductNo(), getPrice(), getBrand());
	}

	@Override
	public int compareTo(Product product) {
		return this.productNo - product.productNo;
	}
	
	
}
