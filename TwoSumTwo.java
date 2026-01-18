import java.util.Arrays;
import java.util.HashMap;

class TSTSolution{
    public int[] twoSum(int[] numbers, int target) {
        int[] ans = new int[2];
        HashMap<Integer,Integer> num = new HashMap();
        for(int i=0; i<numbers.length;i++){
            if(num.containsKey(target-numbers[i])){
                ans[0]=num.get(target-numbers[i])+1;
                ans[1]=i+1;
                break;
            }else {
                num.put(numbers[i],i);
            }
        }

        return ans;
    }
    }
public class TwoSumTwo {
    public static void main(String[] args) {
        TSTSolution sol = new TSTSolution();
        int[] nums = {-1,0};
        int target = -1;
        System.out.println(Arrays.toString(sol.twoSum(nums,target)));
    }
}
