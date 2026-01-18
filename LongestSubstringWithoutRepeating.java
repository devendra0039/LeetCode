import java.util.HashSet;

class LSWRSolution {
    public int lengthOfLongestSubstring(String s) {
        int longestLength = 0;
        HashSet<Character> charSet = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            if (charSet.contains(s.charAt(i))) {
                charSet.clear();
                charSet.add(s.charAt(i));
            } else {
                charSet.add(s.charAt(i));
                if (charSet.size() > longestLength) {
                    longestLength = charSet.size();
                }
            }
        }

//        int i=0;
//        for (int k=0;k<s.length();k++){
//            for(int l=i; l<k;l++){
//                if(s.charAt(k)==s.charAt(l)){
//                    i=l;
//                }
//            }
//        }
        return longestLength;
    }
}

public class LongestSubstringWithoutRepeating {
    public static void main(String[] args) {
        LSWRSolution sol = new LSWRSolution();
        String s = "abcabcbb";
        System.out.println(sol.lengthOfLongestSubstring(s));
    }
}
