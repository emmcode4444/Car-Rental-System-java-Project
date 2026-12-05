
package operations;

public interface Rentable {

    // Check car availability
    boolean isAvailable();

    // Calculate rental price
    double calculateRentalPrice(int days);
}
