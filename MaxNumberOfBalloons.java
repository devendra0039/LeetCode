import java.util.HashMap;
import java.util.Map;

class SolutionMNOB{
    public int maxNumberOfBalloons(String text) {
        int maxBalloons=Integer.MAX_VALUE;
        char[] chars = text.toCharArray();
        Map<Character,Integer> ballonCount = new HashMap<>();
        ballonCount.put('b',0);
        ballonCount.put('a',0);
        ballonCount.put('l',0);
        ballonCount.put('o',0);
        ballonCount.put('n',0);
        for(char chr : chars){
            if(ballonCount.containsKey(chr)){
                int count = ballonCount.get(chr);
                ballonCount.put(chr,count+1);
            }
        }
        for(char chr : ballonCount.keySet()){
           if(chr == 'l' || chr == 'o'){
               int count = ballonCount.get(chr)/2;
               if(count<maxBalloons){
                   maxBalloons=count;
               }
           }else {
               int count = ballonCount.get(chr);
               if(count<maxBalloons){
                   maxBalloons=count;
               }
           }
        }
        return maxBalloons;
    }
}

public class MaxNumberOfBalloons {
    public static void main(String[] args) {
        String text = "nlaebolko";
        String text1 = "loonbalxballpoon";
        String text2 = "leetcode";
        SolutionMNOB sol = new SolutionMNOB();
        System.out.println(sol.maxNumberOfBalloons(text2));
    }
}
