class MSSolution{
    public int maxSubArray(int[] nums) {
//       int maxSoFar = nums[0];
//       int maxEndingHere = nums[0];
//       for(int i=1; i<nums.length;i++){
//           maxEndingHere = Math.max(maxEndingHere+nums[i-1],maxEndingHere);
//           maxSoFar = Math.max(maxEndingHere,maxSoFar);
//
//       }
//       return maxSoFar;

        int max = Integer.MIN_VALUE;
        for(int i=1; i<nums.length;i++){
            int j = Math.max(nums[i]+nums[i-1],nums[i]);
            nums[i]=j;
        }

        for(int i=0;i<nums.length;i++){
            if(nums[i]>max){
                max=nums[i];
            }
        }
        return max;
    }
}

public class MaximumSubarray {
    public static void main(String[] args) {
        MSSolution sol = new MSSolution();
        int[] nums = {5,4,-1,7,8};
        System.out.println(sol.maxSubArray(nums));
    }
}
