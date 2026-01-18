class IPSolution {
    public boolean isPalindrome(String s) {

        StringBuilder str = new StringBuilder();
        StringBuilder revStr = new StringBuilder();
        int n = s.length()-1;
        for (int i = 0; i <= n; i++) {
           if((s.charAt(i)<58 && s.charAt(i)>47) || (s.charAt(i)<91 && s.charAt(i)>64) || (s.charAt(i)<123 && s.charAt(i)>96)){
               str.append(s.charAt(i));
           }
            if((s.charAt(n-i)<58 && s.charAt(n-i)>47) || (s.charAt(n-i)<91 && s.charAt(n-i)>64) || (s.charAt(n-i)<123 && s.charAt(n-i)>96)){
                revStr.append(s.charAt(n-i));
            }
        }
        return str.toString().equalsIgnoreCase(revStr.toString());
    }
}

public class IsPalindrome {
    public static void main(String[] args) {
        IPSolution sol = new IPSolution();
        String s = "A man, a plan, a canal: Panama";
        System.out.println(sol.isPalindrome(s));
    }
}
