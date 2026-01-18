import java.util.Arrays;

class ProductOfArrayExceptSelfSolution{
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] productOfArray = new int[n];
        int numberOfZero=0;
        int productValueOfArray = 1;
        for(int i=0; i<n;i++){
            if(nums[i] != 0){
                productValueOfArray*=nums[i];
            }else {
                numberOfZero++;
            }
            if(numberOfZero>=2){
                break;
            }
        }
        for(int i=0; i<n; i++){
            if(numberOfZero >=2){
                productOfArray[i]=0;
            } else if (numberOfZero==1) {
                if(nums[i]!=0){
                    productOfArray[i]=0;
                }else {
                    productOfArray[i]=productValueOfArray;
                }
            }else {
                productOfArray[i]=(productValueOfArray/nums[i]);
            }
        }
        return productOfArray;
    }
}
public class ProductOfArrayExceptSelf {
    public static void main(String[] args) {
        int[] nums = {-1,1,0,-3,3};
        ProductOfArrayExceptSelfSolution sol = new ProductOfArrayExceptSelfSolution();
        System.out.println(Arrays.toString(sol.productExceptSelf(nums)));
    }
}
