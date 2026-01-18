class LRCRSolution{
    public int characterReplacement(String s, int k) {
        int longestRepetingCharacterLength = 0;
        for(int i=0; i<s.length();i++){
            int replacedCount = 0;
            int count = 1;
            for(int j=i+1;j<s.length();j++){
                if(s.charAt(i) == s.charAt(j)){
                    count++;
                } else if (replacedCount<k) {
                    replacedCount++;
                    count++;
                } else {
                    break;
                }
                if(j==s.length()-1 && replacedCount<k && i > 0 ){
                    for(int l=i-1; l>=0; l--){
                        if(s.charAt(l) == s.charAt(i)){
                            count++;
                        } else if (replacedCount<k) {
                            replacedCount++;
                            count++;
                        } else {
                            break;
                        }
                    }
                }
            }
            if(count>longestRepetingCharacterLength){
                longestRepetingCharacterLength=count;
            }
        }
        return longestRepetingCharacterLength;
    }
}

public class LongestRepeatingCharacterReplacement {
    public static void main(String[] args) {
        String s = "AABABBAD";
        int k=1;
        LRCRSolution sol = new LRCRSolution();
        System.out.println(sol.characterReplacement(s,k));
    }
}
