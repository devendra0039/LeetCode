import java.util.Arrays;

public class isSubsequence {
    public static void main(String[] args) {
        String s="aaaaaa";
        String t="bbaaaa";
        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();
        int l=0;
        char[] newArr = new char[sArray.length];
        for(int i=0; i<sArray.length;i++){
            for(int j=l; j<tArray.length;j++){
                if(sArray[i]==tArray[j]){
                    newArr[i]= sArray[i];
                    l=j+1;
                    break;
                }
            }
        }
        if(Arrays.equals(newArr,sArray)){
            System.out.println(true);
        }
        else{
            System.out.println(false);
        }
    }
}
