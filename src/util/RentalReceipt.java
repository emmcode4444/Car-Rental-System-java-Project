
package util;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class RentalReceipt {

    // Generate rental receipt
    public static void generateReceipt(
            int rentalId,
            int carId,
            int customerId,
            String carName,
            String customerName,
            int days,
            double totalPrice) {

        String fileName = "Rental_Receipt_" + rentalId + ".txt";

        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write("====================================\n");
            writer.write("       CAR RENTAL SYSTEM RECEIPT\n");
            writer.write("====================================\n\n");

            writer.write("Rental ID: " + rentalId + "\n");
            writer.write("Customer ID: " + customerId + "\n");
            writer.write("Customer Name: " + customerName + "\n");
            writer.write("Car ID: " + carId + "\n");
            writer.write("Car Name: " + carName + "\n");
            writer.write("Rental Days: " + days + "\n");
            writer.write("Rental Date: " + LocalDate.now() + "\n");

            writer.write("------------------------------------\n");
            writer.write("Total Rental Price: Rs. " + totalPrice + "\n");
            writer.write("------------------------------------\n\n");

            writer.write("Thank you for choosing our Car Rental System!\n");

            System.out.println("Rental receipt generated successfully!");
            System.out.println("Receipt File: " + fileName);

        } catch (IOException e) {

            System.out.println("Error generating receipt: " + e.getMessage());
        }
    }
}
