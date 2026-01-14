package chapter06;

public class Product {
	String name;
	int price;
	float discountRate;
	
	public Product() {
		// TODO Auto-generated constructor stub
	}  
	
	
	
	public Product(String name, int price) {
		super();
		this.name = name;
		this.price = price;
	}



	public Product(String name, int price, float discountRate) {
		super();
		this.name = name;
		this.price = price;
		this.discountRate = discountRate;
	}



	public void showInfo() {
		this.name = name;
		this.price = price;
		this.discountRate = discountRate;
		System.out.println("상품명: " + name);
		System.out.println("원가: " + price);
		System.out.println("할인된 가격: " + (int)(price-(price*discountRate)));
	}



}
