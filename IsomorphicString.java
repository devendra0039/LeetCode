import java.util.HashMap;

class SolutionIso{
    public boolean isIsomorphic(String s, String t) {
        String[] sArr = s.split("");
        String[] tArr = t.split("");
        HashMap<String,String> map = new HashMap<>();
        boolean res = true;
        if(s.length() != t.length() ){
            res = false;
        }else {
            for (int i=0; i<sArr.length; i++){
                if(map.containsKey(sArr[i])){
                    if(map.get(sArr[i]).equals(tArr[i])){
                        continue;
                    }else {
                        res = false;
                        break;
                    }
                }else {
                    if(map.containsValue(tArr[i])){
                        res = false;
                    }
                    map.put(sArr[i],tArr[i]);
                }
            }
        }
        return  res;
    }
}

public class IsomorphicString {
    public static void main(String[] args) {
        SolutionIso sol = new SolutionIso();
        String s = "badc";
        String t = "baba";
        boolean res = sol.isIsomorphic(s,t);
        System.out.println(res);
    }
}
