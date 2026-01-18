import java.util.ArrayList;

class RDFSASolution {
    public int removeDuplicates(int[] nums) {
        int count = 1;
        ArrayList<Integer> newArray = new ArrayList<>();
        if (nums.length < 3)
            return nums.length;
        newArray.add(nums[0]);
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                count++;
                if (count < 3) {
                    newArray.add(nums[i]);
                }
            } else {
                newArray.add(nums[i]);
                count = 1;
            }
        }
        for(int i=0;i<newArray.size();i++){
            nums[i]=newArray.get(i);
        }
        return newArray.size();


        //optimised approch


//        int n = nums.length;
//        int j = 1;
//        for(int i = 1; i < n; i++) {
//            if(j == 1 || nums[i] != nums[j-2]) {
//                nums[j] = nums[i];
//                j++;
//            }
//        }
//
//        return j;

    }
}

public class RemoveDuplicatesFromSortedArray {
    public static void main(String[] args) {
        RDFSASolution sol = new RDFSASolution();
        int[] nums = {1,1,1,2,2,3};
        System.out.println(sol.removeDuplicates(nums));
    }
}
