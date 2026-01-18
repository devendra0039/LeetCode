import java.util.Arrays;
class SolutionSC{
    public void sortColors(int [] nums){
        if(nums.length>1){
            int i=0;
            int l=nums.length-1;
            int [] newNums = new int[nums.length];
            for(int k=0; k<nums.length;k++){
                if(nums[k]==0){
                    newNums[i]=0;
                    i++;
                } else if (nums[k]==2) {
                    newNums[l]=2;
                    l--;
                }
            }
            System.out.println(Arrays.toString(newNums));
        }
    }
}
public class SortColors {
    public static void main(String[] args) {
        int [] nums = {2,0,2,1,1,0};
        SolutionSC sol = new SolutionSC();
        sol.sortColors(nums);
        System.out.println(Arrays.toString(nums));
    }
}
