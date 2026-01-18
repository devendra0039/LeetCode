import java.util.ArrayList;
import java.util.HashMap;

//zero parameter
interface ZeroParameter {
    void print();
}

class LambdaExpressionImpl {

    //two parameter
    public void printHmap(HashMap<Integer, String> hMap) {
        hMap.forEach((key, value) -> System.out.println(key + " " + value));
    }

    //one parameter
    public void printMap(ArrayList<String> list) {
        list.forEach(s -> System.out.print(s + " "));
    }
}


public class LambdaExpression {

    static void zeroParameterImpl( ZeroParameter zeroParameter) {
        zeroParameter.print();
    }
    public static void main(String[] args) {
        LambdaExpressionImpl impl = new LambdaExpressionImpl();
        zeroParameterImpl(()-> System.out.println("Hello World"));
        HashMap<Integer, String> hMap = new HashMap<Integer, String>();
        hMap.put(1,"Devendra");
        hMap.put(2,"Kumar");
        hMap.put(3,"Sahu");
        impl.printHmap(hMap);
        ArrayList<String> list = new ArrayList<String>();
        list.add("Devendra");
        list.add("Kumar");
        list.add("Sahu");
        impl.printMap(list);
    }
}
