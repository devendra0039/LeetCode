class SolutionPI{
    public int pivotIndex(int[] nums) {
        int totalSum=0;
        int lSum=0;
        for(int ele:nums){
            totalSum+=ele;
        }
        for(int i=0; i<nums.length;i++){
            totalSum-=nums[i];
            if(totalSum==lSum){
                return i;
            }
            lSum+=nums[i];
        }
        return -1;

    }
}

public class PivotIndex {
    public static void main(String[] args) {
        int [] nums = {1,7,3,6,5,6};
        SolutionPI sol = new SolutionPI();
        System.out.println(sol.pivotIndex(nums));
    }
}
