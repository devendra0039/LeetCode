import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

class VPPSolution{

    public Character getOpnedParanteses(Character ch){
        if(ch == ')')
            return '(';
        else if (ch == ']') {
            return '[';
        }else
            return '{';
    }
    public boolean isValid(String s) {
        if(s.length()%2!=0)
            return false;
        List<Character> listofOpenParanteses = new ArrayList<>();
        listofOpenParanteses.add('(');
        listofOpenParanteses.add('[');
        listofOpenParanteses.add('{');
        LinkedList<Character> openedParantheses = new LinkedList<>();
        for (Character ch : s.toCharArray()){
            if(listofOpenParanteses.contains(ch)){
                openedParantheses.add(ch);
            }else {
                if(openedParantheses.size() == 0)
                    return false;
                if(getOpnedParanteses(ch) == openedParantheses.getLast()){
                    openedParantheses.removeLast();
                }else
                    return false;
            }
        }
        if(openedParantheses.size()!=0)
            return false;
        return true;
    }
}

public class ValidParantheses {
    public static void main(String[] args) {
        String s = "){";
        VPPSolution sol = new VPPSolution();
        System.out.println(sol.isValid(s));
    }
}
