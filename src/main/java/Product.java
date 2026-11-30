package src.main.java;

public class Product {

    private String name;
    private int count;

    public Product(String name) {
        this.name = name;
        this.count = 0;
    }

    public void addItems(int items) {
        count += items;
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }
}
