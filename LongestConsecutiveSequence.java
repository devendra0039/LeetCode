import java.util.Arrays;
import java.util.HashSet;

class SolutionLC{
    public int longestConsecutive(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        Arrays.sort(nums);
        int LongestStrike = 1;
        int previousLongestStrike = 1;
        for(int i=0; i<nums.length;i++){
            if(i<nums.length-1){
                if(nums[i+1]-nums[i]==1){
                    LongestStrike++;
                } else if (nums[i+1]-nums[i]==0) {
                    LongestStrike=LongestStrike;
                } else {
                    if(LongestStrike>previousLongestStrike){
                        previousLongestStrike=LongestStrike;
                    }
                    LongestStrike=1;
                }
            }
        }
        if(LongestStrike>previousLongestStrike){
            return LongestStrike;
        }
        return previousLongestStrike;
    }
}


public class LongestConsecutiveSequence {
    public static void main(String[] args) {
//        int[] nums = {100,4,200,1,3,2};
//        int[] nums = {0,3,7,2,5,8,4,6,0,1};
        int[] nums = {9,1,4,7,3,-1,0,5,8,-1,6};
        SolutionLC sol = new SolutionLC();
        System.out.println(sol.longestConsecutive(nums));
    }
}
