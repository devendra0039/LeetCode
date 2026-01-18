class BestTimeToBuyAndSellStockSolution{
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int n=prices.length;
        int val = 0;
        if (n<=1)
            return val;
        for(int i=1; i<n;i++){
            if(prices[i]<prices[val]){
                val=i;
            }else {
                int profit = prices[i]-prices[val];
                if(profit>maxProfit)
                    maxProfit=profit;
            }
        }
        return maxProfit;
    }
}

public class BestTimeToBuyAndSellStock {
    public static void main(String[] args) {
        int[] prices = {7,1,5,3,6,4};
        BestTimeToBuyAndSellStockSolution sol = new BestTimeToBuyAndSellStockSolution();
        System.out.println("Max profit :- " + sol.maxProfit(prices));
    }
}
