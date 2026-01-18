import java.util.Arrays;
import java.util.HashSet;

class SolutionUEA{
    public int numUniqueEmails(String[] emails) {
        HashSet<String> emailSet = new HashSet<>();
        for( String email : emails){
            String[] splitedEmail =  email.split("@");
            String[] name = splitedEmail[0].split("\\+");
            String newName = "";
            if(name[0].contains(".")){
                String[] newName1 = name[0].split("\\.");
                for(String nameEle : newName1){
                    newName=newName+nameEle;
                }
            }else {
                newName = name[0];
            }
            String newEmail = newName +"@"+splitedEmail[1];
            System.out.println(newEmail);
            emailSet.add(newEmail);
        }
        return emailSet.size();
    }
}

public class UniqueEmailAdress {
    public static void main(String[] args) {
        String[] emails = {"test.email+alex@leetcode.com","test.e.mail+bob.cathy@leetcode.com","testemail+david@lee.tcode.com"};
        SolutionUEA sol = new SolutionUEA();
        int num = sol.numUniqueEmails(emails);
        System.out.println(num);
    }
}
