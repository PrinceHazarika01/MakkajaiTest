package sales.model;

public class Item {
    private String name;
    private int quantity;
    private double price;

    public Item(int quantity, String name, double price) {
        this.quantity = quantity;
        this.name = name;
        this.price = price;
    }

    public boolean isImported() {
        return name.toLowerCase().contains("imported");
    }

    public boolean isExemption() {
        String toLower = name.toLowerCase();
        return toLower.contains("book") || toLower.contains("chocolate") || toLower.contains("pill");
    }

    public int getQuantity() {
        return quantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
