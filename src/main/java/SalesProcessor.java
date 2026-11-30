package src.main.java;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

public class SalesProcessor {

    private Map<Integer, Customer> customers = new TreeMap<>();
    private Map<Integer, Product> products = new TreeMap<>();

    public void readSales(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                processLine(line, lineNumber);
            }
        } catch (IOException e) {
            System.out.println("Error: could not read file \"" + fileName + "\" (" + e.getMessage() + ")");
        }
    }

    private void processLine(String line, int lineNumber) {
        line = line.trim();
        if (line.isEmpty()) {
            return;
        }

        String[] fields = line.split("\\s+");
        if (fields.length != 7) {
            System.out.println("Skipping line " + lineNumber + " (expected 7 fields): " + line);
            return;
        }

        try {
            int customerID = Integer.parseInt(fields[0]);
            String firstName = fields[1];
            String lastName = fields[2];
            int productID = Integer.parseInt(fields[3]);
            String productName = fields[4];
            double singleItemPrice = Double.parseDouble(fields[5]);
            int itemsPurchased = Integer.parseInt(fields[6]);

            if (singleItemPrice < 0 || itemsPurchased < 0) {
                System.out.println("Skipping line " + lineNumber + " (negative value): " + line);
                return;
            }

            Product product = products.get(productID);
            if (product == null) {
                product = new Product(productName);
                products.put(productID, product);
            }
            product.addItems(itemsPurchased);

            Customer customer = customers.get(customerID);
            if (customer == null) {
                customer = new Customer(firstName, lastName);
                customers.put(customerID, customer);
            }
            customer.addToBill(singleItemPrice * itemsPurchased);
        } catch (NumberFormatException e) {
            System.out.println("Skipping line " + lineNumber + " (invalid number): " + line);
        }
    }

    public void printCustomers() {
        System.out.println();
        System.out.println("                    CUSTOMER BILLS                    ");
        System.out.printf("%-12s %-25s %15s%n", "CustomerID", "Name", "Total Bill");
        System.out.println("                                                      ");
        for (Map.Entry<Integer, Customer> entry : customers.entrySet()) {
            Customer c = entry.getValue();
            System.out.printf("%-12d %-25s %15s%n", entry.getKey(), c.getName(),
                    String.format("$%.2f", c.getTotalBill()));
        }
        System.out.println("Total customers: " + customers.size());
    }

    public void printProducts() {
        System.out.println();
        System.out.println("                  PRODUCTS PURCHASED                  ");
        System.out.printf("%-12s %-25s %15s%n", "ProductID", "Product", "Items Purchased");
        System.out.println("                                                      ");
        for (Map.Entry<Integer, Product> entry : products.entrySet()) {
            Product p = entry.getValue();
            System.out.printf("%-12d %-25s %15d%n", entry.getKey(), p.getName(), p.getCount());
        }
        System.out.println("Total products: " + products.size());
    }
}
