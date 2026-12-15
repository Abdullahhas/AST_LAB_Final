package shop;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private static final Map<String, Double> CATALOGUE = Map.of(
            "Pen", 2.0,
            "Notebook", 5.0,
            "Backpack", 40.0,
            "Headphones", 60.0
    );

    private final Map<String, Integer> items = new HashMap<>();
    private String discountCode = null;

    public void addItem(String item, int quantity) {
        if (!CATALOGUE.containsKey(item)) {
            throw new IllegalArgumentException("Unknown item: " + item);
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        int currentQty = items.getOrDefault(item, 0);
        if (currentQty + quantity > 10) {
            throw new IllegalArgumentException("Maximum 10 of any one item allowed");
        }
        items.put(item, currentQty + quantity);
    }

    public void removeItem(String item) {
        items.remove(item);
    }

    public int getQuantity(String item) {
        return items.getOrDefault(item, 0);
    }

    public boolean containsItem(String item) {
        return items.containsKey(item);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void applyDiscountCode(String code) {
        if ("SAVE10".equals(code)) {
            this.discountCode = code;
        } else if ("SAVE20".equals(code)) {
            if (getSubtotal() < 100.0) {
                throw new IllegalArgumentException("SAVE20 requires a subtotal of $100 or more");
            }
            this.discountCode = code;
        } else {
            throw new IllegalArgumentException("Invalid code");
        }
    }

    public double getSubtotal() {
        double subtotal = 0.0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            subtotal += CATALOGUE.get(entry.getKey()) * entry.getValue();
        }
        return round(subtotal);
    }

    public double getDiscountedSubtotal() {
        double subtotal = getSubtotal();
        if ("SAVE10".equals(discountCode)) {
            return round(subtotal * 0.90);
        } else if ("SAVE20".equals(discountCode) && subtotal >= 100.0) {
            return round(subtotal * 0.80);
        }
        return subtotal;
    }

    public double getShipping() {
        if (items.isEmpty()) {
            return 0.0;
        }
        return getDiscountedSubtotal() >= 50.0 ? 0.0 : 5.0;
    }

    public double getTotal() {
        return round(getDiscountedSubtotal() + getShipping());
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}