package src.main.java;

public class Customer {

    private String firstName;
    private String lastName;
    private double totalBill;

    public Customer(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.totalBill = 0;
    }

    public void addToBill(double amount) {
        totalBill += amount;
    }

    public String getName() {
        return firstName + " " + lastName;
    }

    public double getTotalBill() {
        return totalBill;
    }
}
