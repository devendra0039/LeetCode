import javax.swing.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class  PISSolution{
    public boolean checkInclusion(String s1, String s2) {
        if(s2.length()<s1.length()){
            return false;
        }
        int i=0;
        int j=s1.length();
        char[] s1Arr = s1.toCharArray();
        Arrays.sort(s1Arr);
        while (i<=s2.length()-s1.length()){
            char[] s1LenArr = new char[s1.length()];
            for(int k=i; k<j;k++){
                s1LenArr[k-i]=s2.charAt(k);
            }
            Arrays.sort(s1LenArr);
            if(Arrays.equals(s1Arr,s1LenArr)){
                return true;
            }
            i++;
            j++;
        }
        return false;
    }
}
public class PermutationInString {
    public static void main(String[] args) {
//        String s1 = "adc", s2="dcdad";
        String s1 = "hello", s2="ooolleoooleh";
        PISSolution sol = new PISSolution();
        System.out.println(sol.checkInclusion(s1,s2));
    }
}
