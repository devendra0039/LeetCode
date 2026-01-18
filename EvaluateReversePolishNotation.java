import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class ERPNSolution{
    private Integer getSum(int a, int b){
        return a+b;
    }
    private Integer getSubtract(int a, int b){
        return a-b;
    }
    private Integer getMultiple(int a, int b){
        return a*b;
    }
    private Integer getDivide(int a, int b){
        return a/b;
    }
    public int evalRPN(String[] tokens) {
        
        List<String> listOfOprator = Arrays.asList("+","-","*","/");
        List<Integer> listOfInteger = new ArrayList<>();
        for(int i=0;i<tokens.length;i++){
            if(listOfOprator.contains(tokens[i])){
                int firstInteger = listOfInteger.get(listOfInteger.size()-2);
                int secondInteger = listOfInteger.get(listOfInteger.size()-1);
                Integer val = 0;
                if(tokens[i].equals("+")){
                    val = getSum(firstInteger,secondInteger);
                } else if (tokens[i].equals("-")) {
                    val =getSubtract(firstInteger,secondInteger);
                } else if (tokens[i].equals("*")){
                    val =getMultiple(firstInteger,secondInteger);
                }else {
                    val =getDivide(firstInteger,secondInteger);
                }
                listOfInteger.remove(listOfInteger.size()-2);
                listOfInteger.remove(listOfInteger.size()-1);
                listOfInteger.add(val);
            }else {
                listOfInteger.add(Integer.valueOf(tokens[i]));
            }
        }
        return listOfInteger.get(0);
    }
}

public class EvaluateReversePolishNotation {
    public static void main(String[] args) {
        ERPNSolution sol = new ERPNSolution();
        String[] tokens={"2","1","+","3","*"};
        System.out.println(sol.evalRPN(tokens));
    }
}
