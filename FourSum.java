import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class FSSolution{
    public Set<List<Integer>> fourSum(int[] nums, int target) {
        Set<List<Integer>> ans = new HashSet<>();
        Arrays.sort(nums);
        int i=0;
        while (nums[i]<target){

        }
        return ans;
    }
}

public class FourSum {
    public static void main(String[] args) {
        FSSolution sol = new FSSolution();
        int[] nums={-2,-1,0,0,1,2};
        int target = 0;
        System.out.println(sol.fourSum(nums,target));
    }
}
