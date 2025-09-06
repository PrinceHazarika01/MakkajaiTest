package sales.service;

import sales.model.Item;

public class TaxCalculator {

    public double calculateTax(Item item) {
        double rate = 0.0;
        if (!item.isExemption()) 
            rate += 0.10;
        if (item.isImported()) 
            rate += 0.05;
        return round(item.getPrice() * rate);
    }

    public double calculateTotal(Item item) {
        return item.getPrice() + calculateTax(item);
    }

    private double round(double value) {
        return Math.ceil(value * 20) / 20.0;
    }
}
