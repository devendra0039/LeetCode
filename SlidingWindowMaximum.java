import java.util.Arrays;
import java.util.HashMap;

class SWMSolution{
    int[] maxKey = {Integer.MIN_VALUE};
    int max=Integer.MIN_VALUE;
    public int getMaxValue(int[] arr, int i, int j){
        if(i<=maxKey[0]){
            if(arr[maxKey[0]]<arr[j]){
                maxKey[0]=j;
                max=arr[j];
            }
        }else {
            max=Integer.MIN_VALUE;
            for (int a=i;a<=j;a++){
                if(arr[a]>max){
                    max=arr[a];
                    maxKey[0]=a;
                }
            }
        }

        return max;
    }
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] maxVal = new int[nums.length-k+1];
        int i=0;
        int j=k-1;
        while (i<=nums.length-k){
            maxVal[i]=getMaxValue(nums,i,j);
            i++;
            j++;
        }
        return  maxVal;

    }
}
public class SlidingWindowMaximum {
    public static void main(String[] args) {
        SWMSolution sol = new SWMSolution();
        int[] nums = {9,8,9,8};
        int k = 3;
        System.out.println(Arrays.toString(sol.maxSlidingWindow(nums,k)));
    }
}
