import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMap {
    public static void main(String[] args) {
        List<List<Integer>> arr = new ArrayList<>();
        arr.add(Arrays.asList(1,2));
        arr.add(Arrays.asList(3,4));
        arr.add(Arrays.asList(5,6));
        System.out.println(arr);
        List<Integer> newArr = arr.stream().flatMap(list->list.stream()).collect(Collectors.toList());
        System.out.println(newArr);
    }
}
