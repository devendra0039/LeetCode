import java.util.*;

class MWSSolution{
//    Methode 1
//    ===================================================================
//    public String minWindow(String s, String t) {
//        StringBuilder finalSubStr = new StringBuilder();
//        if(t.length()>s.length())
//            return finalSubStr.toString();
//        List<Character> sList = new ArrayList<>();
//        for(int i=0; i<t.length();i++){
//            sList.add(t.charAt(i));
//        }
//        List<Character> sListCopy = new ArrayList<>(sList);
//        int i=0;
//        while (i<=s.length()){
//            int nextI=0;
//            StringBuilder subStr = new StringBuilder();
//            for (int j=i; j<s.length();j++){
//                if(sList.contains(s.charAt(j)) && sListCopy.size() == sList.size()-1 && nextI==0 ){
//                    nextI=j;
//                }
//                if(sListCopy.contains(s.charAt(j))){
//                    sListCopy.remove(sListCopy.indexOf(s.charAt(j)));
//                    subStr.append(s.charAt(j));
//                    if(sListCopy.size()==0)
//                        break;
//                } else if (sListCopy.size()<sList.size()) {
//                    subStr.append(s.charAt(j));
//                }
//            }
//            if(nextI!=0)
//                i=nextI;
//            else
//                i++;
//
//            if(subStr.length()<finalSubStr.length() && sListCopy.size()==0)
//                finalSubStr=subStr;
//            else if (finalSubStr.length()==0 && sListCopy.size()==0) {
//                finalSubStr=subStr;
//            }
//            sListCopy = new ArrayList<>(sList);
//        }
//        return finalSubStr.toString();
//    }


//    Methode 2
//    ===================================================================================
    public String minWindow(String s, String t) {
        if (s.isEmpty() || t.isEmpty()) {
            return "";
        }
        Map<Character, Integer> dictT = new HashMap<>();
        for (char c : t.toCharArray()) {
            int count = dictT.getOrDefault(c, 0);
            dictT.put(c, count + 1);
        }

        int required = dictT.size();
        int l = 0, r = 0;
        int formed = 0;

        Map<Character, Integer> windowCounts = new HashMap<>();
        int[] ans = { -1, 0, 0 };

        while (r < s.length()) {
            char c = s.charAt(r);
            int count = windowCounts.getOrDefault(c, 0);
            windowCounts.put(c, count + 1);

            if (dictT.containsKey(c) && windowCounts.get(c).intValue() == dictT.get(c).intValue()) {
                formed++;
            }

            while (l <= r && formed == required) {
                c = s.charAt(l);

                if (ans[0] == -1 || r - l + 1 < ans[0]) {
                    ans[0] = r - l + 1;
                    ans[1] = l;
                    ans[2] = r;
                }

                windowCounts.put(c, windowCounts.get(c) - 1);
                if (dictT.containsKey(c) && windowCounts.get(c).intValue() < dictT.get(c).intValue()) {
                    formed--;
                }

                l++;
            }

            r++;
        }

        return ans[0] == -1 ? "" : s.substring(ans[1], ans[2] + 1);
    }

    public String minWindow2(String s, String t) {
        StringBuilder str = new StringBuilder();
        int slen=s.length(),tlen=t.length();
        if(slen<tlen)
            return str.toString();
        int required = 0;
        LinkedList<Integer> indexList = new LinkedList<>();
        int[] finalIndex = {0,Integer.MAX_VALUE};
        List<Character> listOfT = new ArrayList<>();
        for(char ch : t.toCharArray()){
            listOfT.add(ch);
        }
        List<Character> listOfTCopy = new ArrayList<>(listOfT);
        for(int i=0; i<slen;i++){
            if(listOfT.contains(s.charAt(i))){
                indexList.add(i);
                required++;
                if(listOfTCopy.contains(s.charAt(i))){
                    listOfTCopy.remove(listOfTCopy.indexOf(s.charAt(i)));
                }
            }
            if(required == tlen){
                if(listOfTCopy.isEmpty()){
                    if(indexList.getLast()- indexList.getFirst() < finalIndex[1]-finalIndex[0]){
                        finalIndex[0]= indexList.getFirst();
                        finalIndex[1]= indexList.getLast();
                    }
                    listOfTCopy.add(s.charAt(indexList.getFirst()));
                }else {
                    for (int a=1;a<indexList.size();a++){
                        char ch = s.charAt(indexList.getFirst());
                        if(ch == s.charAt(indexList.get(a))){
                            break;
                        }
                        if(a==indexList.size()-1){
                            listOfTCopy.add(s.charAt(indexList.getFirst()));
                        }
                    }
                }
                indexList.removeFirst();
                required--;
            }
        }
        if(finalIndex[1]<slen){
            for(int i=finalIndex[0];i<=finalIndex[1];i++){
                str.append(s.charAt(i));
            }
        }
        return str.toString();

    }

}
public class MinimumWindowSubstring {
    public static void main(String[] args) {
        String s="aaaaaaaaaaaabbbbbcdd", t="abcdd";
        MWSSolution sol = new MWSSolution();
        System.out.println(sol.minWindow2(s,t));
    }
}
