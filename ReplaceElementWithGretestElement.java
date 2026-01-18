import java.lang.reflect.Array;
import java.util.Arrays;

public class ReplaceElementWithGretestElement {
    public static void main(String[] args) {
        int[] arr = {17,18,5,4,6,1};
        for(int i=0; i<arr.length; i++){
            int last = i+1;
            if(i+1 == arr.length){
                arr[i]=-1;
            }else{
                for(int j=i+2; j<arr.length;j++){
                    if(arr[j] > arr[last]){
                        last = j;
                    }
                }
                arr[i]=arr[last];
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
