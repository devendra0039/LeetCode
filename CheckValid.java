import java.util.ArrayList;
import java.util.HashSet;

class SolutionCV{
    public boolean checkValid(int[][] matrix) {
        int n = matrix.length;
        for(int i=0;i<n;i++){
            HashSet<Integer> nums = new HashSet<>();
            HashSet<Integer> nums2 = new HashSet<>();
            for(int j=0;j<n;j++){
                int num = matrix[i][j];
                int num2 = matrix[j][i];
                if(nums.contains(num)){
                    return false;
                }else {
                    nums.add(num);
                }
                if(nums2.contains(num2)){
                    return false;
                }else {
                    nums2.add(num2);
                }
            }
        }
        return true;
    }
}

public class CheckValid {
    public static void main(String[] args) {
        SolutionCV sol = new SolutionCV();
        int[][] matrix = {{1,1,1},{1,2,3},{1,2,3}};
        System.out.println(sol.checkValid(matrix));
    }
}
