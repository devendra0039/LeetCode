import java.util.HashMap;

class SolutionME{
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> count = new HashMap<Integer, Integer>();
        int majorityElement = 0;
        for (int i=0; i<nums.length; i++){
            if(count.containsKey(nums[i])){
                count.put(nums[i],count.get(nums[i])+1);
            }else {
                count.put(nums[i],0);
            }
        }
        for(int ele : count.keySet()){
            if(!count.containsKey(majorityElement)){
                majorityElement=ele;
            }
            if(count.get(ele)>count.get(majorityElement)){
                majorityElement=ele;
            }
        }
        return  majorityElement;
    }
}
public class MajorityElement {
    public static void main(String[] args) {
        SolutionME sol = new SolutionME();
        int[] nums = {3,2,3};
        System.out.println(sol.majorityElement(nums));
    }
}
