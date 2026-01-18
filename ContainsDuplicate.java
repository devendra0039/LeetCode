import java.util.Arrays;

class ContainsDuplicateSolution{
    public boolean containsDuplicate(int[] nums) {
        Arrays.sort(nums);
        boolean res = false;
        int n = nums.length;
        if(n<=1)
            return res;
        for(int i=1; i<n; i++){
            if(nums[i]==nums[i-1]){
                res = true;
                break;
            }
        }
        return res;
    }
}

public class ContainsDuplicate {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4};
        ContainsDuplicateSolution sol = new ContainsDuplicateSolution();
        System.out.println(sol.containsDuplicate(nums));
    }
}
