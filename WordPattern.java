import java.util.HashMap;
import java.util.Map;

class SolutionWP{
    public boolean wordPattern(String pattern, String s) {
        String[] patternArray = pattern.split("");
        String[] stringsArray = s.split(" ");
        Map<String,String> map = new HashMap<>();
        if(patternArray.length != stringsArray.length){
            return false;
        }else {
            for(int i=0; i<patternArray.length;i++){
                if(map.containsKey(patternArray[i])){
                    if(map.get(patternArray[i]).equalsIgnoreCase(stringsArray[i])){
                        continue;
                    }else {
                        return false;
                    }
                } else {
                    if(map.containsValue(stringsArray[i])){
                        return false;
                    }
                    map.put(patternArray[i],stringsArray[i]);
                }
            }
            return true;
        }
    }
}

public class WordPattern {
    public static void main(String[] args) {
        String pattern = "abba";
        String s = "dog dog dog dog";
        SolutionWP sol = new SolutionWP();
        System.out.println(sol.wordPattern(pattern,s));
    }
}
