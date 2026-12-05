
package model;

import operations.Rentable;

public class Car implements Rentable {

    private int carId;
    private String brand;
    private String model;
    private String category;
    private double pricePerDay;
    private boolean available;

    // Constructor
    public Car(int carId, String brand, String model,
               String category, double pricePerDay,
               boolean available) {

        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.category = category;
        this.pricePerDay = pricePerDay;
        this.available = available;
    }

    // Getter methods
    public int getCarId() {
        return carId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getCategory() {
        return category;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    // Setter method
    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Implementing interface method
    @Override
    public double calculateRentalPrice(int days) {
        return pricePerDay * days;
    }

    // Display car details
    public void displayDetails() {

        System.out.println("Car ID: " + carId);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Category: " + category);
        System.out.println("Price Per Day: " + pricePerDay);
        System.out.println("Available: " + available);
        System.out.println("----------------------------");
    }
}
