package models;

public class Vehicle {
	
	
	private String manufacturer;    
	private String model;
    private int year;
    private String vin;
    private String color;
    private double price;
    
    
    public Vehicle(String manufacturer, String model, int year, String vin, String color, double price) {
		super();
		this.manufacturer = manufacturer;
		this.model = model;
		this.year = year;
		this.vin = vin;
		this.color = color;
		this.price = price;
	}
	
	

    public String getManufacturer() {
		return manufacturer;
	}
	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public String getVin() {
		return vin;
	}
	public void setVin(String vin) {
		this.vin = vin;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	
	

}
