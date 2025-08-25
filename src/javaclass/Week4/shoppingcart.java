package javaclass.Week4;

public class shoppingcart {

    public static double calculateTotal(double[] prices) {
        double total = 0;

        for (double price : prices) {
            total += price;
        }

        // Apply discount based on total
        if (total > 1000) {
            total *= 0.80; // 20% discount
        } else if (total > 600) {
            total *= 0.90; // 10% discount
        }

        return total;
    }

    public static void main(String[] args) {
        double[] prices = {250.0, 300.0, 500.0, 200.0};
        double total = calculateTotal(prices);
        System.out.println("Total cost after discount: $" + total);
    }
}

