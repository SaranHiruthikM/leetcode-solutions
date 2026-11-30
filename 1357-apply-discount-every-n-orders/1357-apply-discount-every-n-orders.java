class Cashier {
    int n;
    int discount;
    HashMap<Integer, Integer> map;
    int curr;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<products.length; i++){
            map.put(products[i], prices[i]);
        }
        this.map = map;
    }
    
    public double getBill(int[] product, int[] amount) {
        curr++;
        double bill = 0;
        for(int i=0; i<product.length; i++){
            bill += (map.get(product[i]) * amount[i]);
        }

        if(curr % n == 0){
            bill *= ((100.0 - discount) / 100);
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */