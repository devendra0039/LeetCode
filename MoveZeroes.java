import java.util.Arrays;

class MZSolution{
    public void moveZeroes(int[] nums) {
        int a=0;
        for(int i=0; i<nums.length; i++){
            if(nums[i]!=0){
                nums[a]=nums[i];
                a++;
            }
        }
        for (int i=a;i<nums.length;i++){
            nums[i]=0;
        }
    }
}
public class MoveZeroes {
    public static void main(String[] args) {
        MZSolution sol = new MZSolution();
        int[] nums={2,1,0,3,12};
        sol.moveZeroes(nums);
        System.out.println(Arrays.toString(nums));
    }
}
