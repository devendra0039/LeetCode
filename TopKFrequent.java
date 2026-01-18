import java.util.*;

class SolutionTKF{

    private static Map<Integer, Integer> sortByValue(Map<Integer, Integer> unsortedMap) {
        List<Map.Entry<Integer, Integer>> list = new LinkedList<>(unsortedMap.entrySet());

        // Custom comparator to compare entries by values
        Comparator<Map.Entry<Integer, Integer>> valueComparator = (entry1, entry2) ->
                entry2.getValue().compareTo(entry1.getValue());

        // Sorting the list using the comparator
        list.sort(valueComparator);

        // Creating a new LinkedHashMap to preserve the order of insertion
        Map<Integer, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<Integer, Integer> entry : list) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }

        return sortedMap;
    }
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> count = new HashMap<>();
        int[] newArr = new int[k];
        int added=0;

        for(int i=0; i<nums.length;i++){
            int j=nums.length-1-i;
            if(i<j){
                if(count.containsKey(nums[i])){
                    count.put(nums[i],count.get(nums[i])+1);
                }else {
                    count.put(nums[i],1);
                }
                if(count.containsKey(nums[j])){
                    count.put(nums[j],count.get(nums[j])+1);
                }else {
                    count.put(nums[j],1);
                }
            } else if (i==j) {
                if(count.containsKey(nums[i])){
                    count.put(nums[i],count.get(nums[i])+1);
                }else {
                    count.put(nums[i],1);
                }
            } else {
                break;
            }
        }

        Map<Integer, Integer> sortedMap = sortByValue(count);

        for(int num : sortedMap.keySet()){
            newArr[added]=num;
            added++;
            if(added==k)
                break;
        }
        return newArr;
    }

}

public class TopKFrequent {
    public static void main(String[] args) {
//        int [] nums = {3,2,3,1,2,4,5,5,6,7,7,8,2,3,1,1,1,10,11,5,6,2,4,7,8,5,6};
        int []  nums = {1,1,1,2,2,2,3,3,3,4,4,4};
        int k = 2;
        SolutionTKF sol = new SolutionTKF();
        System.out.println(Arrays.toString(sol.topKFrequent(nums,k)));
    }
}
