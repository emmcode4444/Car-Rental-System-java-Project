
package model;

import java.time.LocalDate;
import operations.RentalOperations;

public class Rental extends RentalOperations {

    private int rentalId;
    private int carId;
    private int customerId;
    private LocalDate rentalDate;
    private LocalDate returnDate;
    private double totalPrice;
    private String status;

    // Constructor
    public Rental(int rentalId, int carId, int customerId,
                  LocalDate rentalDate, LocalDate returnDate,
                  double totalPrice, String status) {

        this.rentalId = rentalId;
        this.carId = carId;
        this.customerId = customerId;
        this.rentalDate = rentalDate;
        this.returnDate = returnDate;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    // Getter methods
    public int getRentalId() {
        return rentalId;
    }

    public int getCarId() {
        return carId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }

    // Setter methods
    public void setStatus(String status) {
        this.status = status;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    // Method Overriding
    @Override
    public double calculateRentalPrice(double pricePerDay, int days) {
        return pricePerDay * days;
    }

    // Method Overloading
    // Calculate rental price with discount
    public double calculateRentalPrice(
            double pricePerDay, int days, double discountPercentage) {

        double total = pricePerDay * days;
        double discount = total * discountPercentage / 100;

        return total - discount;
    }

    // Display rental details
    public void displayDetails() {

        System.out.println("Rental ID: " + rentalId);
        System.out.println("Car ID: " + carId);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Rental Date: " + rentalDate);
        System.out.println("Return Date: " + returnDate);
        System.out.println("Total Price: " + totalPrice);
        System.out.println("Status: " + status);
    }
}
