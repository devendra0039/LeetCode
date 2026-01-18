import java.util.Arrays;

class RDSolution{
    public void removeDuplicate(int[] arr){
        int n = arr.length;
        int j=0;
        for(int i=1; i<n; i++){
            if(arr[i] != arr[j]){
                j++;
                if(i-j>=1){
                    arr[j]=arr[i];
                }
            }
        }
        while(j<n-1){
            j++;
            arr[j]=0;
        }
    }
}

public class RemoveDuplicate {
    public static void main(String[] args) {
        int[] arr = {1,2,2,3,3,3,4,4,5,5,6,7};
        RDSolution solution = new RDSolution();
        solution.removeDuplicate(arr);
        System.out.println(Arrays.toString(arr));
    }
}
