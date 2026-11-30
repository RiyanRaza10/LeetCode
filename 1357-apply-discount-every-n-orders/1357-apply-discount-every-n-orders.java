class Cashier {
    int custCnt;
    int N;
    int discnt;
    HashMap<Integer , Integer> map = new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {
        N =  n;
        discnt = discount;

        for(int i=0 ; i<prices.length ; i++){
            map.put(products[i] , prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        custCnt++;
        double bill = 0;
        for(int i=0 ; i<product.length ; i++){
            bill += (double)(amount[i]) * (double)(map.get(product[i]));
        }

        if(custCnt % N == 0){
            return bill * (double)((100 - discnt) / 100.0);
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */