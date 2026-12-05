
package util;

public class RentalNotification extends Thread {

    private int rentalId;
    private String customerName;
    private String carName;

    // Constructor
    public RentalNotification(int rentalId,
                              String customerName,
                              String carName) {

        this.rentalId = rentalId;
        this.customerName = customerName;
        this.carName = carName;
    }

    // Thread task
    @Override
    public void run() {

        System.out.println("\n===== RENTAL NOTIFICATION =====");

        System.out.println("Notification started in background...");

        System.out.println("Hello, " + customerName + "!");
        System.out.println("Your rental has been confirmed.");
        System.out.println("Car: " + carName);
        System.out.println("Rental ID: " + rentalId);

        System.out.println("Thank you for choosing our service!");

        System.out.println("Notification completed.");
    }
}
