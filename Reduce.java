import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Reduce {
    public static void main(String[] args) {
        List<Integer> arr = List.of(1, 2, 3, 4, 5, 6, 7, 8);
        List<Integer> even = arr.stream().reduce(new ArrayList<Integer>(), (a, b) -> {
                    if (b % 2 == 0)
                        a.add(b);
                    return a;
                }, (a, b) -> {
                    a.addAll(b);
                    return a;
                }
        );
        List<Integer> neweven = arr.stream().filter(n-> n%2==0 ).collect(Collectors.toList());
        System.out.println(neweven);
        System.out.println(even);
    }
}
