import java.util.Arrays;

class SolutionNGE{
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        for(int i=0; i<nums1.length;i++){
            for (int j=0; j<nums2.length;j++){
                if(nums1[i]==nums2[j]){
                    if(j == nums2.length-1){
                        nums1[i]=-1;
                    }else {
                        for(int k=j;k<nums2.length;k++){
                            if(k == nums2.length-1){
                                nums1[i]=-1;
                            }else if (nums2[k+1] > nums1[i]){
                                nums1[i]=nums2[k+1];
                                break;
                            }
                        }
                        break;
                    }
                }
            }
        }
        return nums1;
    }
}
public class NextGreaterElement {
    public static void main(String[] args) {
        SolutionNGE sol = new SolutionNGE();
        int[] nums1= {1,3,5,2,4};
        int[] nums2 ={6,5,4,3,2,1,7};
        int[] res = sol.nextGreaterElement(nums1,nums2);
        System.out.println(Arrays.toString(res));
    }
}
