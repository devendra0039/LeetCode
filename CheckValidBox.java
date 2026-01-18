import java.util.HashSet;

class cVBSolution{
    public boolean isValidBox(String[][] board,int start,int end){
        HashSet<String> numsInBox = new HashSet<>();
        for(int i = start; i<end;i++){
            for(int j = i; j<end;j++){
                String rowBoxElement = board[i][j];
                String columnBoxElement = board[j][i];
                if((numsInBox.contains(rowBoxElement) && !rowBoxElement.equals(".")) || (numsInBox.contains(columnBoxElement)  && !columnBoxElement.equals("."))){
                    return false;
                }else {
                    numsInBox.add(rowBoxElement);
                    numsInBox.add(columnBoxElement);
                }
            }
        }
        return true;
    }
}

public class CheckValidBox {
    public static void main(String[] args) {
        cVBSolution sol = new cVBSolution();

        String[][] board = {{"5","3","."},
                            {"6",".","."},
                            {".","9","8"}};

        System.out.println(sol.isValidBox(board,0,3));

    }
}
