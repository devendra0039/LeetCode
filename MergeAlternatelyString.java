class MASSolution{
    public String mergeAlternately(String word1, String word2) {
//        String ans = "";
//        for (int i=0; i<word1.length()||i<word2.length();i++){
//            if(i<word1.length())
//                ans+=word1.charAt(i);
//            if(i<word2.length())
//                ans+=word2.charAt(i);
//        }
//        return ans;

        ////////////////////

        StringBuilder result = new StringBuilder();
        for(int i=0;i<word1.length()||i<word2.length();i++){
            if(i<word1.length()){
                result.append(word1.charAt(i));
            }
            if(i<word2.length()){
                result.append(word2.charAt(i));
            }
        }
        return result.toString();

    }
}
public class MergeAlternatelyString {
    public static void main(String[] args) {
        String w1= "ab";
        String w2= "pqrs";
        MASSolution sol = new MASSolution();
        System.out.println(sol.mergeAlternately(w1,w2));
    }
}
