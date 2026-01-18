import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class SolutionFDN{
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> disappearedNumbers = new ArrayList<>();
        Set<Integer> numsSet = new HashSet<>();
        for(int num : nums){
            numsSet.add(num);
        }
        for (int i=1;i<=nums.length;i++){
            if(!numsSet.contains(i)){
                disappearedNumbers.add(i);
            }
            if(nums.length - numsSet.size()==disappearedNumbers.size()){
                break;
            }
        }
        return disappearedNumbers;
    }
}

public class FindDisappearedNumbers {
    public static void main(String[] args) {
        SolutionFDN sol = new SolutionFDN();
        int[] nums = {4,3,2,7,8,2,3,1};
        List<Integer> result = sol.findDisappearedNumbers(nums);
        System.out.println(result.toString());
    }
}
