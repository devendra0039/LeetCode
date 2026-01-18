//There are broadly 3 types of operations that are carried over streams namely as follows as depicted from the image shown above:
//1. Intermediate operations - return a stream
//filter(), map(), flatMap(), sorted()
//2. Terminal operations - return a value
//forEach(), reduce(), collect(), count(), match()
//3. Short-circuit operations
//allMatch(), anyMatch(), noneMatch(), findFirst(), findAny()


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Streamm {
    public static void main(String[] args) {

        //Sequential Stream
        List<String> list = Arrays.asList( "Hello",
                "G", "E", "E", "K", "S!");
        System.out.println(list);
        list.stream().forEach(System.out::print);
        System.out.println();

        //Parallel Stream
        list.parallelStream().forEach(System.out::print); // returns value in unordered fashion because of parallel stream
        System.out.println();

        //to make parallel stream ordered we use forEachOrdered
        list.parallelStream().forEachOrdered(System.out::print);
        System.out.println();

        List<String> result = list.stream().map(s-> s+"World").collect(Collectors.toList());
        System.out.println(result.toString());

        Stream<String> newStream = Stream.of("Hello", "World", "Geeks");
        newStream.map(n->n+n).forEach(n-> System.out.println(n));


        List<Integer> newIntegerValue = List.of(1,2,3,3,4,5,6,6,7,8,9,10);
        newIntegerValue.stream().distinct().sorted().map(n->n*10).filter(n->n%20==0).forEach(System.out::print);
    }
}
