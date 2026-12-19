
package shop;

import java.util.HashMap;
import java.util.Map;

public class Cart {

    private final Map<String, Double> catalogue = Map.of(
        "Pen", 2.0,
        "Notebook", 5.0,
        "Backpack", 40.0,
        "Headphones", 60.0
    );

    private final Map<String, Integer> items = new HashMap<>();

    private double discountRate = 0.0;

    // Add an item to the cart
    public void addItem(String item, int quantity) {

        if (quantity < 1) {
            throw new IllegalArgumentException(
                "Quantity must be at least 1"
            );
        }

        if (!catalogue.containsKey(item)) {
            throw new IllegalArgumentException("Unknown item");
        }

        int currentQuantity = getQuantity(item);

        if (quantity > 10 - currentQuantity) {
            throw new IllegalArgumentException(
                "Maximum quantity is 10 per item"
            );
        }

        items.put(item, currentQuantity + quantity);
    }

    // Remove an item from the cart
    public void removeItem(String item) {
        items.remove(item);
    }

    // Get the quantity of an item
    public int getQuantity(String item) {
        return items.getOrDefault(item, 0);
    }

    // Check whether an item exists in the cart
    public boolean containsItem(String item) {
        return items.containsKey(item);
    }

    // Calculate the subtotal before discount
    public double getSubtotal() {

        double subtotal = 0.0;

        for (Map.Entry<String, Integer> entry : items.entrySet()) {

            String item = entry.getKey();
            int quantity = entry.getValue();

            subtotal += catalogue.get(item) * quantity;
        }

        return subtotal;
    }

    // Apply a discount code
    public void applyDiscount(String code) {

        if ("SAVE10".equals(code)) {

            discountRate = 0.10;

        } else if ("SAVE20".equals(code)) {

            if (getSubtotal() >= 100.0) {
                discountRate = 0.20;
            } else {
                discountRate = 0.0;
            }

        } else {

            throw new IllegalArgumentException("Invalid code");
        }
    }

    // Calculate subtotal after discount
    public double getDiscountedSubtotal() {

        double subtotal = getSubtotal();

        if (discountRate == 0.20 && subtotal < 100.0) {
            return subtotal;
        }

        return subtotal - (subtotal * discountRate);
    }

    // Calculate shipping charges
    public double getShipping() {

        if (items.isEmpty()) {
            return 0.0;
        }

        if (getDiscountedSubtotal() >= 50.0) {
            return 0.0;
        }

        return 5.0;
    }

    // Calculate the final cart total
    public double getTotal() {
        return getDiscountedSubtotal() + getShipping();
    }
}
