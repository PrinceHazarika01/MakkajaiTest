package sales;

import java.util.*;
import sales.model.Item;
import sales.service.TaxCalculator;

public class SalesTaxApp {

    private static final TaxCalculator taxCalculator = new TaxCalculator();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter number of items:");
            int noOfitems = sc.nextInt();
            sc.nextLine();

            List<String> basket = new ArrayList<>();
            for (int i = 0; i < noOfitems; i++) {
                String line = sc.nextLine();
                basket.add(line);
            }

            List<Item> items = parseItems(basket);
            printReceipt(items);
            
            sc.close();
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format! Please enter valid integers/doubles.");
        } catch (IllegalArgumentException e) {
            System.out.println("Input error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            sc.close();
        }
    }

    private static List<Item> parseItems(List<String> lines) {
        List<Item> items = new ArrayList<>();
        for (String line : lines) {
            /*
                "1 imported bottle of perfume at 27.99"
                "1 bottle of perfume at 18.99"
                "1 packet of headache pills at 9.75"
                "1 imported box of chocolates at 11.25"
             */
            String[] p = line.split(" at ");
            String[] qtyAndName = p[0].split(" ", 2);
            items.add(new Item(
                    Integer.parseInt(qtyAndName[0]),
                    qtyAndName[1],
                    Double.parseDouble(p[1])
            ));
        }
        return items;
    }

    private static void printReceipt(List<Item> items) {
        double total = 0;
        double taxes = 0;

        for (Item item : items) {
            double tax = taxCalculator.calculateTax(item);
            double itemTotal = taxCalculator.calculateTotal(item);

            taxes += tax;
            total += itemTotal;

            System.out.printf("%d %s: %.2f%n", 
                    item.getQuantity(), 
                    item.getName(), 
                    itemTotal);
        }

        System.out.printf("Sales Taxes: %.2f%nTotal: %.2f%n%n", taxes, total);
    }
}
