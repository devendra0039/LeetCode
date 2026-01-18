import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class ValidString {
    public static void main(String[] args) {
        int n=4;
        int k=2;
        int Totalcount=0;
        String[] arr= {"hello","play","bottle","chair"};
        for (String str : arr) {
            int count = 0;
            if(str.contains("a")){
                count+=1;
            }
            if(str.contains("e")){
                count+=1;
            }
            if(str.contains("i")){
                count+=1;
            }
            if(str.contains("o")){
                count+=1;
            }
            if(str.contains("u")){
                count+=1;
            }
            if(count==k){
                Totalcount+=1;
            }

        }
        System.out.println(Totalcount);
    }
}
