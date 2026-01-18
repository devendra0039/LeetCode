import java.util.HashSet;

public class duplicate {

    public static void main(String[] args) {
        int[] nums = {1,2,3,4,1};
        HashSet<Integer> arr = new HashSet<Integer>();
        for(int i=0; i<nums.length; i++){
            if(arr.contains(nums[i])){
                System.out.println(true);
            }
            arr.add(nums[i]);
        }
        System.out.println(false);
    }

}
