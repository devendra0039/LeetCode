class MPTSolution{
    public int maxProfit(int[] prices) {
        int mProf = 0;
        for(int i=0; i<prices.length-1;i++){
            if(prices[i+1]-prices[i]>0){
                mProf+=prices[i+1]-prices[i];
            }
        }
        return mProf;
    }
}
public class MaxProfitTwo {
    public static void main(String[] args) {
        MPTSolution sol = new MPTSolution();
        int[] prices = {7,1,5,3,6,4};
        System.out.println(sol.maxProfit(prices));
    }
}
