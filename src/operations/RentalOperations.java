
package operations;

public abstract class RentalOperations {

    // final constant: value cannot be changed
    public static final int MIN_RENTAL_DAYS = 1;

    public static final String RENTAL_POLICY =
            "Rental duration must be at least one day.";

    // Abstract method
    public abstract double calculateRentalPrice(
            double pricePerDay, int days
    );

    // final method: cannot be overridden by child classes
    public final boolean isValidRentalDays(int days) {
        return days >= MIN_RENTAL_DAYS;
    }

    // Display rental policy
    public void displayRentalPolicy() {

        System.out.println("\n===== RENTAL POLICY =====");
        System.out.println(RENTAL_POLICY);
        System.out.println("Minimum rental days: " + MIN_RENTAL_DAYS);
    }
}
