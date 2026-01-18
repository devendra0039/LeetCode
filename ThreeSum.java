import java.util.*;
import java.util.stream.Collectors;

class TSSolution{
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> temp = new HashSet<>();
        Arrays.sort(nums);
        for(int i=0; i<nums.length;i++){
            int target = -nums[i];
            Set<Integer> val = new HashSet<>();
            for(int j=i+1; j<nums.length;j++){
                List<Integer> arr = new ArrayList<>();
                if(val.contains(target-nums[j])){
                    arr.add(nums[i]);
                    arr.add(target-nums[j]);
                    arr.add(nums[j]);
                    temp.add(arr);
                }else {
                    val.add(nums[j]);
                }
            }
        }
     return temp.stream().collect(Collectors.toList());
    }
}
public class ThreeSum {
    public static void main(String[] args) {
        TSSolution sol = new TSSolution();
        int[] nums = {-4, -1, -1, 0, 1, 2};
        System.out.println(sol.threeSum(nums));
    }
}
