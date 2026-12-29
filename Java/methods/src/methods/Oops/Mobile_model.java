package Oops;

class Mobile{
	private String brand;
	private String model;
	private double price;
	//setter for brand
	public void setBrand(String brand) {
		this.brand=brand;
		
	}
	//getter for brand
	public String getBrand() {
		return brand;
	}
	public void setModel(String model) {
		this.model=model;
	}
	public String getModel() {
		return model;
	}
	public void setPrice(double price) {
		this.price=price;
	}
	public double getPrice() {
		return price;
	}
}
public class Mobile_model {

	public static void main(String[] args) {
		Mobile m1=new Mobile();
		m1.setBrand("Poco");
		m1.setModel("M65G");
		m1.setPrice(15000);
		System.out.println("Brand:"+m1.getBrand());
		System.out.println("Model:"+m1.getModel());
		System.out.println("price:"+m1.getPrice());
		
			
		}

	}


