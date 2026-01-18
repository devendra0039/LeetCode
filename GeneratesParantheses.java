import java.util.ArrayList;
import java.util.List;

class GPSolution{


    public void recurse(List<String> res, int left, int right, String s, int n) {
        if (s.length() == n * 2) {
            res.add(s);
            return;
        }

        if (left < n) {
            recurse(res, left + 1, right, s + "(", n);
        }

        if (right < left) {
            recurse(res, left, right + 1, s + ")", n);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        recurse(res, 0, 0, "", n);
        return res;
    }
}
public class GeneratesParantheses {
    public static void main(String[] args) {
        int n=3;
        GPSolution sol = new GPSolution();
        System.out.println(sol.generateParenthesis(n));
    }
}
