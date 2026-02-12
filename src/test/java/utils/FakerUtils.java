package utils;

import com.github.javafaker.Faker;

public class FakerUtils {	
    
	
	private static final Faker faker = new Faker();
	
	
	public static String getManufacturer() {		
		return faker.company().name();		
	}
	
	public static String getModel() {		
		return faker.commerce().productName();
	}
	
	public static int getYear() {		
		return faker.number().numberBetween(2000, 2025);
	}
	
	public static String getVin() {		
		return faker.bothify("???##########");
	}
	
	
	public static String getColor() {		
		return faker.color().name();	
	}
	
	public static Double getPrice() {		
		return Double.parseDouble(faker.commerce().price());
	}
	
	
	
	
	

}
