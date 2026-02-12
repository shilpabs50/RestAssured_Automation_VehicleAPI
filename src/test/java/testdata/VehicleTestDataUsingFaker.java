package testdata;

import models.Vehicle;
import utils.FakerUtils;

public class VehicleTestDataUsingFaker {
	

	
	private String manufacturer = FakerUtils.getManufacturer();
	private String model = FakerUtils.getModel();
    private int year = FakerUtils.getYear();    
    private String vin = FakerUtils.getVin(); 
    private String color = FakerUtils.getColor();
    private double price = FakerUtils.getPrice();
	
	
	
	public  VehicleTestDataUsingFaker  withManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
		return this;
	
	}
	
	public  VehicleTestDataUsingFaker  withModel(String model) {
		this.model = model;
		return this;
	
	}
	
	public  VehicleTestDataUsingFaker  withYear(int year) {
		this.year = year;
		return this;
	
	}
	
	public  VehicleTestDataUsingFaker  withVin(String vin) {
		this.vin = vin;
		return this;
	
	}
	
	public  VehicleTestDataUsingFaker  withColor(String color) {
		this.color = color;
		return this;
	
	}
	
	public  VehicleTestDataUsingFaker  withPrice(Double price) {
		this.price = price;
		return this;
	
	}
	
	
	
	public Vehicle build() {
		
		return new Vehicle(manufacturer,model,year,vin,color,price);
		
	}
	

}
