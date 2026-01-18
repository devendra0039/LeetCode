import java.util.*;

class DTSolution{
    public int[] dailyTemperatures(int[] temperatures) {
//        int[] arr = new int[temperatures.length];
//        for(int i=0; i<temperatures.length;i++){
//            if(i==temperatures.length-1){
//                arr[i]=0;
//                return arr;
//            }
//            int count=0;
//            for(int j=i;j<temperatures.length;j++){
//                if(temperatures[i]<temperatures[j]){
//                    arr[i]=count;
//                    break;
//                }else {
//                    count++;
//                }
//            }
//        }
//        return null;



//        Methode 2
//        =========================
        int[] stack = new int[temperatures.length];
        int top = -1;
        int[] ret = new int[temperatures.length];
        for(int i = 0; i < temperatures.length; i++) {
            while(top > -1 && temperatures[i] > temperatures[stack[top]]) {
                int idx = stack[top--];
                ret[idx] = i - idx;
            }
            stack[++top] = i;
        }
        return ret;
    }


}
public class DailyTemprature {
    public static void main(String[] args) {
        DTSolution sol = new DTSolution();
        int[] temp = {73,74,75,71,69,72,76,73};
        System.out.println(Arrays.toString(sol.dailyTemperatures(temp)));
    }
}
