package src.main.java;

public class Main {
    public static void main(String[] args) {
        SalesProcessor processor = new SalesProcessor();
        processor.readSales("Sales.txt");
        processor.printCustomers();
        processor.printProducts();
    }
}
