
package model;

public class Customer extends Person {

    private int customerId;

    // Constructor
    public Customer(int customerId, String name,
                    String phone, String email) {

        super(name, phone, email);
        this.customerId = customerId;
    }

    // Getter
    public int getCustomerId() {
        return customerId;
    }

    // Setter
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    // Method Overriding
    @Override
    public void displayDetails() {

        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + getName());
        System.out.println("Phone: " + getPhone());
        System.out.println("Email: " + getEmail());
    }
}
