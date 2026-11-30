class Cashier {
    int n;
    int discount;
    int[] products;
    int[] prices;
    int count = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
    }

    public double getBill(int[] product, int[] amount) {
        count++;
        double bill = 0;
        for (int i = 0; i < product.length; i++) {
            for (int j = 0; j < products.length; j++) {
                if (products[j] == product[i]) {
                    bill += prices[j] * amount[i];
                    break;
                }
            }
        }
        if (count % n == 0) {
            return bill * (100 - discount) / 100;
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */