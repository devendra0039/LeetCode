class VPSolution{
    public boolean deletedFromLast(String s, int i, int j){
        while (i<j){
            if(s.charAt(i)!=s.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }

    public boolean deletedFromFirst(String s, int i, int j){
        while (i<j){
            if(s.charAt(i)!=s.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }

    public boolean validPalindrome(String s) {
        int n = s.length();
        int i=0;
        int j=n-1;
        while (i<j){
            if(s.charAt(i)!=s.charAt(j)){
                if(s.charAt(i)==s.charAt(j-1) && s.charAt(i+1)==s.charAt(j)){
                    return deletedFromLast(s, i, --j) || deletedFromFirst(s,++i,++j);
                } else if(s.charAt(i)==s.charAt(j-1)){
                    return deletedFromLast(s, i, --j);
                } else if (s.charAt(i+1)==s.charAt(j)) {
                   return deletedFromFirst(s, ++i, j);
                } else {
                    return false;
                }
            }
            i++;
            j--;
        }
        return true;
    }
}

public class ValidPalindrome {
    public static void main(String[] args) {
        VPSolution sol = new VPSolution();
        String str = "ebcbbececabbacecbbcbe";
        System.out.println(sol.validPalindrome(str));
    }
}
