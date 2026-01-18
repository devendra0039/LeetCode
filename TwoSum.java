import java.util.Arrays;

class TwoSumSolution{
    public int[] twoSum(int[] nums, int target) {
        int[] res = new int[2];
        int n= nums.length;
        for(int i=0; i<n-1; i++){
            for (int j=i+1; j<n; j++){
                if(target==nums[i]+nums[j]){
                    res[0]=i;
                    res[1]=j;
                }
            }
        }
        return res;
    }
}
public class TwoSum {
    public static void main(String[] args) {
        long startTime = System.nanoTime();
        TwoSumSolution solution = new TwoSumSolution();
        int[] nums = {2,7,11,15};
        int target = 9;
        System.out.println(Arrays.toString(solution.twoSum(nums,target)));
        long endTime = System.nanoTime();
        long duration = (endTime - startTime);
        System.out.println("Execution time in milliseconds: " + (duration / 1000000.0));
    }
}
