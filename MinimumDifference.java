import java.util.Arrays;

class MDSolution{
    public int minimumDifference(int[] nums, int k) {
        int minDiff=Integer.MAX_VALUE;
        if(k==1)
            return 0;
        else{
            Arrays.sort(nums);
            int i=0;
            int j=k-1;
            while (j<nums.length){
                int min=nums[j++]-nums[i++];
                if(minDiff>min)
                    minDiff=min;
            }
            return minDiff;
        }
    }
}

public class MinimumDifference {
    public static void main(String[] args) {
        MDSolution sol = new MDSolution();
        int[] nums = {87063,61094,44530,21297,95857,93551,9918};
        int k=6;
        System.out.println(sol.minimumDifference(nums,k));
    }
}
