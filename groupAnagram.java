import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> newArr = new ArrayList<>();
        HashMap<String, List<String>> map = new HashMap<>();

        if (strs.length == 1) {
            newArr.add(Arrays.asList(strs));
            return newArr;
        } else {
            for (String str : strs) {
                char[] splitedArray = str.toCharArray();
                List<String> arr = new ArrayList<>();
                Arrays.sort(splitedArray);
                if(map.containsKey(String.valueOf(splitedArray))){
                    map.get(String.valueOf(splitedArray)).add(str);
                }else {
                    map.put(String.valueOf(splitedArray),arr);
                    map.get(String.valueOf(splitedArray)).add(str);
                }
            }
            return new ArrayList<>(map.values());
        }
    }
}


public class groupAnagram {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
//        String [] strs = {"",""};
        List<List<String>> result = solution.groupAnagrams(strs);
        System.out.println(result.toString());
    }

    // given a list of Intigers count the number of elements that is > 20 after squaring the integer using java 8

}
