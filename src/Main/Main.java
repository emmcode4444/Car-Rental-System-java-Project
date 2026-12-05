package Main;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

import database.DBConnection;
import model.Car;
import model.Customer;
import model.Rental;
import util.RentalReceipt;
import util.RentalNotification;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // Display all cars using ArrayList
    public static void displayCars() {

        ArrayList<Car> carList = new ArrayList<>();

        String sql = "SELECT * FROM cars";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Car car = new Car(
                        rs.getInt("car_id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getString("category"),
                        rs.getDouble("price_per_day"),
                        rs.getBoolean("availability")
                );

                carList.add(car);
            }

            System.out.println("\n===== CAR DETAILS =====");

            for (Car car : carList) {
                car.displayDetails();
            }

        } catch (SQLException e) {
            System.out.println("Error displaying cars: " + e.getMessage());
        }
    }

    // Display all customers using ArrayList
    public static void displayCustomers() {

        ArrayList<Customer> customerList = new ArrayList<>();

        String sql = "SELECT * FROM customers";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Customer customer = new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email")
                );

                customerList.add(customer);
            }

            System.out.println("\n===== CUSTOMER DETAILS =====");

            for (Customer customer : customerList) {

                // Polymorphism: overridden method
                customer.displayDetails();

                System.out.println("----------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying customers: " + e.getMessage());
        }
    }

    // Register a new customer
    public static void registerCustomer() {

        System.out.println("\n===== REGISTER NEW CUSTOMER =====");

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        Customer customer = new Customer(0, name, phone, email);

        String sql =
                "INSERT INTO customers (name, phone, email) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, customer.getName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getEmail());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Customer registered successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error registering customer: " + e.getMessage());
        }
    }

    // Delete a customer
    public static void deleteCustomer() {

        System.out.println("\n===== DELETE CUSTOMER =====");

        displayCustomers();

        System.out.print("Enter customer ID to delete: ");
        int customerId;

        try {
            customerId = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid customer ID!");
            return;
        }

        String checkSql =
                "SELECT rental_id FROM rentals WHERE customer_id = ?";

        String deleteSql =
                "DELETE FROM customers WHERE customer_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setInt(1, customerId);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                System.out.println(
                        "Customer cannot be deleted because rental history exists."
                );
                return;
            }

            PreparedStatement deletePs = con.prepareStatement(deleteSql);
            deletePs.setInt(1, customerId);

            int result = deletePs.executeUpdate();

            if (result > 0) {
                System.out.println("Customer deleted successfully!");
            } else {
                System.out.println("Customer ID not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting customer: " + e.getMessage());
        }
    }

    // Update customer details
    public static void updateCustomer() {

        System.out.println("\n===== UPDATE CUSTOMER =====");

        displayCustomers();

        System.out.print("Enter customer ID to update: ");
        int customerId;

        try {
            customerId = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid customer ID!");
            return;
        }

        System.out.print("Enter new customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter new phone number: ");
        String phone = sc.nextLine();

        System.out.print("Enter new email: ");
        String email = sc.nextLine();

        Customer customer = new Customer(customerId, name, phone, email);

        String sql =
                "UPDATE customers SET name = ?, phone = ?, email = ? " +
                        "WHERE customer_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, customer.getName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getEmail());
            ps.setInt(4, customer.getCustomerId());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Customer updated successfully!");
            } else {
                System.out.println("Customer ID not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating customer: " + e.getMessage());
        }
    }

    // Delete a car
    public static void deleteCar() {

        System.out.println("\n===== DELETE CAR =====");

        displayCars();

        System.out.print("Enter car ID to delete: ");
        int carId;

        try {
            carId = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid car ID!");
            return;
        }

        String checkSql =
                "SELECT rental_id FROM rentals WHERE car_id = ?";

        String deleteSql =
                "DELETE FROM cars WHERE car_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setInt(1, carId);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                System.out.println(
                        "Car cannot be deleted because rental history exists."
                );
                return;
            }

            PreparedStatement deletePs = con.prepareStatement(deleteSql);
            deletePs.setInt(1, carId);

            int result = deletePs.executeUpdate();

            if (result > 0) {
                System.out.println("Car deleted successfully!");
            } else {
                System.out.println("Car ID not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting car: " + e.getMessage());
        }
    }

    // Update car details
    public static void updateCar() {

        System.out.println("\n===== UPDATE CAR =====");

        displayCars();

        System.out.print("Enter car ID to update: ");
        int carId;

        try {
            carId = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid car ID!");
            return;
        }

        System.out.print("Enter new brand: ");
        String brand = sc.nextLine();

        System.out.print("Enter new model: ");
        String model = sc.nextLine();

        System.out.print("Enter new category: ");
        String category = sc.nextLine();

        System.out.print("Enter new price per day: ");
        double price;

        try {
            price = Double.parseDouble(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid price!");
            return;
        }

        if (price <= 0) {
            System.out.println("Price must be greater than zero.");
            return;
        }

        String sql =
                "UPDATE cars SET brand = ?, model = ?, category = ?, " +
                        "price_per_day = ? WHERE car_id = ? AND NOT EXISTS " +
                        "(SELECT 1 FROM rentals WHERE rentals.car_id = cars.car_id " +
                        "AND rentals.status = 'Rented')";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, brand);
            ps.setString(2, model);
            ps.setString(3, category);
            ps.setDouble(4, price);
            ps.setInt(5, carId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Car updated successfully!");
            } else {
                System.out.println(
                        "Car not found or currently rented. Update not allowed."
                );
            }

        } catch (SQLException e) {
            System.out.println("Error updating car: " + e.getMessage());
        }
    }

    // Rent a car
    public static void rentCar() {

        System.out.println("\n===== RENT A CAR =====");

        displayCars();

        int carId;
        int customerId;
        int days;

        try {

            System.out.print("Enter car ID: ");
            carId = Integer.parseInt(sc.nextLine());

            System.out.print("Enter customer ID: ");
            customerId = Integer.parseInt(sc.nextLine());

            System.out.print("Enter rental days: ");
            days = Integer.parseInt(sc.nextLine());

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers.");
            return;
        }

        Rental rentalCalculator = new Rental(
                0, carId, customerId,
                LocalDate.now(), LocalDate.now(),
                0, "Rented"
        );

        if (!rentalCalculator.isValidRentalDays(days)) {
            System.out.println("Rental days must be greater than zero.");
            return;
        }

        String carSql =
                "SELECT * FROM cars WHERE car_id = ?";

        String customerSql =
                "SELECT * FROM customers WHERE customer_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                PreparedStatement carPs = con.prepareStatement(carSql);
                carPs.setInt(1, carId);

                ResultSet carRs = carPs.executeQuery();

                if (!carRs.next()) {
                    System.out.println("Car not found!");
                    con.rollback();
                    return;
                }

                Car car = new Car(
                        carRs.getInt("car_id"),
                        carRs.getString("brand"),
                        carRs.getString("model"),
                        carRs.getString("category"),
                        carRs.getDouble("price_per_day"),
                        carRs.getBoolean("availability")
                );

                if (!car.isAvailable()) {
                    System.out.println("Car is not available!");
                    con.rollback();
                    return;
                }

                PreparedStatement customerPs =
                        con.prepareStatement(customerSql);

                customerPs.setInt(1, customerId);

                ResultSet customerRs = customerPs.executeQuery();

                if (!customerRs.next()) {
                    System.out.println("Customer not found!");
                    con.rollback();
                    return;
                }

                Customer customer = new Customer(
                        customerRs.getInt("customer_id"),
                        customerRs.getString("name"),
                        customerRs.getString("phone"),
                        customerRs.getString("email")
                );

                // Method Overloading:
                // Normal rental calculation
                double totalPrice =
                        rentalCalculator.calculateRentalPrice(
                                car.getPricePerDay(), days
                        );

                LocalDate rentalDate = LocalDate.now();
                LocalDate expectedReturnDate = rentalDate.plusDays(days);

                String insertSql =
                        "INSERT INTO rentals " +
                                "(car_id, customer_id, rental_date, return_date, total_price, status) " +
                                "VALUES (?, ?, ?, ?, ?, ?)";

                PreparedStatement insertPs =
                        con.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS);

                insertPs.setInt(1, carId);
                insertPs.setInt(2, customerId);
                insertPs.setDate(3, java.sql.Date.valueOf(rentalDate));
                insertPs.setDate(4, java.sql.Date.valueOf(expectedReturnDate));
                insertPs.setDouble(5, totalPrice);
                insertPs.setString(6, "Rented");

                insertPs.executeUpdate();

                ResultSet generatedKeys = insertPs.getGeneratedKeys();

                int rentalId = 0;

                if (generatedKeys.next()) {
                    rentalId = generatedKeys.getInt(1);
                }

                String updateSql =
                        "UPDATE cars SET availability = 0 " +
                                "WHERE car_id = ? AND availability = 1";

                PreparedStatement updatePs = con.prepareStatement(updateSql);
                updatePs.setInt(1, carId);

                if (updatePs.executeUpdate() == 0) {
                    con.rollback();
                    System.out.println("Car is no longer available!");
                    return;
                }

                con.commit();

                System.out.println("\nCar rented successfully!");
                System.out.println("Rental ID: " + rentalId);
                System.out.println("Total Price: " + totalPrice);
                System.out.println("Expected Return Date: " + expectedReturnDate);

                // File Handling: Generate rental receipt
                String carName = car.getBrand() + " " + car.getModel();

                RentalReceipt.generateReceipt(
                        rentalId,
                        carId,
                        customerId,
                        carName,
                        customer.getName(),
                        days,
                        totalPrice
                );

                // Multithreading: Start notification
                RentalNotification notification =
                        new RentalNotification(
                                rentalId,
                                customer.getName(),
                                carName
                        );

                notification.start();

            } catch (SQLException e) {

                con.rollback();
                System.out.println("Rental failed: " + e.getMessage());

            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // Display rental history
    public static void displayRentalHistory() {

        String sql =
                "SELECT r.rental_id, c.brand, c.model, cu.name, " +
                        "r.rental_date, r.return_date, r.total_price, r.status " +
                        "FROM rentals r " +
                        "JOIN cars c ON r.car_id = c.car_id " +
                        "JOIN customers cu ON r.customer_id = cu.customer_id " +
                        "ORDER BY r.rental_id";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== RENTAL HISTORY =====");

            while (rs.next()) {

                System.out.println("Rental ID: " + rs.getInt("rental_id"));
                System.out.println("Car: " + rs.getString("brand")
                        + " " + rs.getString("model"));
                System.out.println("Customer: " + rs.getString("name"));
                System.out.println("Rental Date: " + rs.getDate("rental_date"));
                System.out.println("Return Date: " + rs.getDate("return_date"));
                System.out.println("Total Price: " + rs.getDouble("total_price"));
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("----------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying rental history: " + e.getMessage());
        }
    }

    // Return a car
    public static void returnCar() {

        System.out.println("\n===== RETURN A CAR =====");

        displayRentalHistory();

        int rentalId;

        try {
            System.out.print("Enter rental ID to return: ");
            rentalId = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid rental ID!");
            return;
        }

        String findSql =
                "SELECT car_id FROM rentals " +
                        "WHERE rental_id = ? AND status = 'Rented'";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                PreparedStatement findPs = con.prepareStatement(findSql);
                findPs.setInt(1, rentalId);

                ResultSet rs = findPs.executeQuery();

                if (!rs.next()) {
                    System.out.println("Active rental not found!");
                    con.rollback();
                    return;
                }

                int carId = rs.getInt("car_id");

                String rentalSql =
                        "UPDATE rentals SET return_date = CURDATE(), " +
                                "status = 'Returned' WHERE rental_id = ?";

                PreparedStatement rentalPs = con.prepareStatement(rentalSql);
                rentalPs.setInt(1, rentalId);
                rentalPs.executeUpdate();

                String carSql =
                        "UPDATE cars SET availability = 1 WHERE car_id = ?";

                PreparedStatement carPs = con.prepareStatement(carSql);
                carPs.setInt(1, carId);
                carPs.executeUpdate();

                con.commit();

                System.out.println("Car returned successfully!");

            } catch (SQLException e) {

                con.rollback();
                System.out.println("Return failed: " + e.getMessage());

            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // Main method
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== CAR RENTAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Display All Cars");
            System.out.println("2. Display All Customers");
            System.out.println("3. Register New Customer");
            System.out.println("4. Rent a Car");
            System.out.println("5. Return a Car");
            System.out.println("6. View Rental History");
            System.out.println("7. Delete Customer");
            System.out.println("8. Delete Car");
            System.out.println("9. Update Car");
            System.out.println("10. Update Customer");
            System.out.println("11. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                choice = 0;
            }

            switch (choice) {

                case 1:
                    displayCars();
                    break;

                case 2:
                    displayCustomers();
                    break;

                case 3:
                    registerCustomer();
                    break;

                case 4:
                    rentCar();
                    break;

                case 5:
                    returnCar();
                    break;

                case 6:
                    displayRentalHistory();
                    break;

                case 7:
                    deleteCustomer();
                    break;

                case 8:
                    deleteCar();
                    break;

                case 9:
                    updateCar();
                    break;

                case 10:
                    updateCustomer();
                    break;

                case 11:
                    System.out.println("Thank you for using Car Rental System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 11);

        sc.close();
    }
}
