import java.util.Stack;

class MGSolution {
    public String makeGood(String s) {
        String ans="";
        Stack<Character> ansStack = new Stack<>();
        for(int i=0;i<s.length();i++){
            if(Character.isUpperCase(s.charAt(i))){
                if(i==0){
                    if(Character.isLowerCase(s.charAt(i+1)) && s.charAt(i)==Character.toUpperCase(s.charAt(i+1))){
                        i++;
                    }else {
                        ansStack.push(s.charAt(i));
                    }
                }else if(i==s.length()-1){
                    if(!ansStack.isEmpty()){
                        if(Character.isLowerCase(ansStack.peek())  && s.charAt(i) == Character.toUpperCase(ansStack.peek())){
                            ansStack.pop();
                        }else {
                            ansStack.push(s.charAt(i));
                        }
                    }else {
                        ansStack.push(s.charAt(i));
                    }
                }else {
                    if(Character.toLowerCase(s.charAt(i))==s.charAt(i+1)){
                        i++;
                    }else if (!ansStack.isEmpty() && Character.toLowerCase(s.charAt(i))==ansStack.peek()){
                        ansStack.pop();
                    }else {
                        ansStack.push(s.charAt(i));
                    }
                }
            }else {
                if(!ansStack.isEmpty() && Character.toUpperCase(s.charAt(i))==ansStack.peek()){
                    ansStack.pop();
                }else {
                    ansStack.push(s.charAt(i));
                }
            }
        }
        for (char ch:ansStack){
            ans+=ch;
        }
        return ans;
    }
}

public class MakeGood {
    public static void main(String[] args) {
        String s = "aRBOzJKUMMHcIJ";
        MGSolution sol = new MGSolution();
        System.out.println(sol.makeGood(s));
    }
}
