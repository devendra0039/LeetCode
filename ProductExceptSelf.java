import java.util.Arrays;

class SolutionPES{
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] productOfArray = new int[n];
        int product =  1;
        for(int i=0;i<n;i++){
             product*=nums[i];
        }
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                int num =1;
                for(int j=0;j<n;j++){
                    if(i==j){
                        continue;
                    }else {
                        num*=nums[j];
                    }
                }
                productOfArray[i]=num;
            }else {
                int num = product/nums[i];
                productOfArray[i]=num;
            }
        }
        return productOfArray;
    }
}

public class ProductExceptSelf {
    public static void main(String[] args) {
        int [] nums = {-1,1,0,-3,3};
        SolutionPES sol = new SolutionPES();
        System.out.println(Arrays.toString(sol.productExceptSelf(nums)));
    }
}
