import java.util.Scanner;

class BSSolution{
    public String BinarySearchImpl(int[] nums, int target){
        int l=0;
        int r=nums.length-1;
        while (l<=r){
            int mid = l+((r-l)/2);
            if(nums[mid]==target)
                return "Element Found at Index : "+Integer.toString(mid);
            else if (target<nums[mid])
                r=mid-1;
            else
                l=mid+1;
        }
        return "Element not Found!";
    }
}
public class BinarySearch {
    public static void main(String[] args) {
        BSSolution sol = new BSSolution();
        int[] nums = {2,6,8,15,27,28,29,30,35,36,40,45,50};
        System.out.println("Enter Number");
        Scanner input = new Scanner(System.in);
        int target = input.nextInt();
        System.out.println(sol.BinarySearchImpl(nums,target));
    }
}
