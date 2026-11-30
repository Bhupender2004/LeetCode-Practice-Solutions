class Cashier {
    HashMap<Integer, Integer> priceMap;
    int n;
    int discount;
    int customerCount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;
        priceMap = new HashMap<>();
        // Store product ID and price
        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;
        double total = 0;
        // Calculate total bill
        for (int i = 0; i < product.length; i++) {

            int price = priceMap.get(product[i]);

            total += price * amount[i];
        }
        // Apply discount to every nth customer
        if (customerCount % n == 0) {

            total = total * (100 - discount) / 100.0;
        }
        return total;
    }
}
