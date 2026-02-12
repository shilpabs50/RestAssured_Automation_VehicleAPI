package testdata;

import models.Vehicle;

public class VehicleTestDefaultDataBuilder {

    // 🔹 Default values assigned here
    private String manufacturer = "Toyota";
    private String model = "Corolla";
    private int year = 2022;
    private String vin = "DEFAULTVIN12345";
    private String color = "White";
    private double price = 20000.00;

    // 🔹 Optional override methods

    public VehicleTestDefaultDataBuilder withManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
        return this;
    }

    public VehicleTestDefaultDataBuilder withModel(String model) {
        this.model = model;
        return this;
    }

    public VehicleTestDefaultDataBuilder withYear(int year) {
        this.year = year;
        return this;
    }

    public VehicleTestDefaultDataBuilder withVin(String vin) {
        this.vin = vin;
        return this;
    }

    public VehicleTestDefaultDataBuilder withColor(String color) {
        this.color = color;
        return this;
    }

    public VehicleTestDefaultDataBuilder withPrice(double price) {
        this.price = price;
        return this;
    }

    // 🔹 Build method
    public Vehicle build() {
        return new Vehicle(manufacturer, model, year, vin, color, price);
    }
}
