class SolutionMP{
    public int maxProfit(int[] prices) {
        int min = Integer.MAX_VALUE;
        int mProf = 0;
        for (int i=0;i<prices.length;i++){
            if(prices[i]<min){
                min=prices[i];
            }
            int prof = prices[i]-min;
            if(prof>mProf){
                mProf=prof;
            }
        }
        return mProf;
    }
}
public class MaxProfit {
    public static void main(String[] args) {
        int[] prices = {7,5,6,3,2,1};
        SolutionMP sol = new SolutionMP();
        System.out.println(sol.maxProfit(prices));
    }
}
