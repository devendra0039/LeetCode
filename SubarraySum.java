
class SASSolution {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for(int j=i;j<nums.length;j++){
                sum+=nums[j];
                if(sum==k){
                    count++;
                }
            }

        }
        return count;
    }
}

public class SubarraySum {
    public static void main(String[] args) {
        SASSolution sol = new SASSolution();
        int[] nums = {1,-1,0};
        int k = 0;
        System.out.println(sol.subarraySum(nums, k));
    }
}
