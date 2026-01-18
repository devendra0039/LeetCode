import java.util.Arrays;

class MSASolution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] temp = new int[m + n];
        int i = 0, j = 0, k = 0;
        if (m > 0 && n > 0) {
            while (i < m || j < n) {
                if (i < m && j<n) {
                    if (nums1[i] < nums2[j]) {
                        temp[k] = nums1[i];
                        k++;
                        i++;
                    } else if (nums1[i] == nums2[j]) {
                        temp[k] = nums1[i];
                        k++;
                        temp[k] = nums2[j];
                        i++;
                        j++;
                        k++;
                    } else {
                        temp[k] = nums2[j];
                        k++;
                        j++;
                    }
                }else if (i<m){
                    temp[k] = nums1[i];
                    k++;
                    i++;
                }else {
                    temp[k] = nums2[j];
                    k++;
                    j++;
                }
            }
            for (int a = 0; a < m + n; a++) {
                nums1[a] = temp[a];
            }
        } else if (m<1) {
            for(int a=0;a<n;a++){
                nums1[a]=nums2[a];
            }
        }

    }
}

public class MergeSortedArray {
    public static void main(String[] args) {
        MSASolution sol = new MSASolution();
        int[] nums1 = {2,0};
        int m = 1;
        int[] nums2 = {1};
        int n = 1;
        sol.merge(nums1, m, nums2, n);
        System.out.println(Arrays.toString(nums1));
    }
}
