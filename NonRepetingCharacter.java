import java.util.HashMap;

public class NonRepetingCharacter {
    Character nonReptingCharCount(String str){
        HashMap<Character,Integer> map = new HashMap<>();
        int n=str.length();
        for(int i=0; i<n;i++){
            int val =map.getOrDefault(str.charAt(i),0)+1;
            map.put(str.charAt(i),val);
        }
        for(int i=0; i<n;i++){
            if(map.get(str.charAt(i)) == 1){
                return str.charAt(i);
            }
        }
        return '_';
    }
    public static void main(String[] args) {
        String str = "Swiss";
        NonRepetingCharacter nonRepetingCharacter = new NonRepetingCharacter();
        System.out.println(nonRepetingCharacter.nonReptingCharCount(str));
    }
}
