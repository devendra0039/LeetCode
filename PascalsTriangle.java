import java.util.ArrayList;
import java.util.List;

class SolutionPT {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> arr = new ArrayList<>();
        for (int i = 1; i <= numRows; i++) {
            List<Integer> newArr = new ArrayList<>();
            for (int j = 1; j <= i; j++) {
                if (j == 1) {
                    newArr.add(1);
                } else if (i == j) {
                    newArr.add(1);
                } else {
                    List<Integer> preArr = new ArrayList<>();
                    preArr = arr.get(i - 2);
                    newArr.add(preArr.get(j - 1) + preArr.get(j - 2));
                }
            }
            arr.add(newArr);
        }
        return arr;
    }
}


public class PascalsTriangle {
    public static void main(String[] args) {
        int numRows = 5;

        SolutionPT sol = new SolutionPT();
        sol.generate(numRows);

        System.out.println(String.valueOf(sol.generate(numRows)));

    }
}
