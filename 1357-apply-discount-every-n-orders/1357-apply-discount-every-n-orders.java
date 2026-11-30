class Cashier {
    private int customers ;
    private int n ;
    private HashMap<Integer,Integer> products ;
    private int discount ;
    public Cashier(int n, int discount, int[] productsList, int[] prices) {
        this.n = n ;
        this.customers = 0 ;
        this.discount = discount ;
        this.products = new HashMap<>() ;
        for(int i = 0 ; i < productsList.length ; i++){
            products.put(productsList[i],prices[i]) ;
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        this.customers++ ;
        double bill = 0 ;
        for(int i = 0 ; i < product.length ; i++){
            bill += 1.0 * this.products.get(product[i]) * amount[i] ;
        }
        if(customers % n != 0) return bill ;
        return bill * (100 - discount) / 100 ;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */