import java.util.HashSet;

class SolutionIVS{
    public boolean isValidRowsAndColumns(String[][] board){
        for(int i=0;i<9;i++){
            HashSet<String>  numInRows = new HashSet<>();
            HashSet<String>  numInColumns = new HashSet<>();
            for (int j=0;j<9;j++){
                String rowElement=board[i][j];
                String columnElement=board[j][i];
                if(numInRows.contains(rowElement) && !rowElement.equals(".")){
                    return false;
                }else {
                    numInRows.add(rowElement);
                }
                if(numInColumns.contains(columnElement) && !columnElement.equals(".")){
                    return false;
                }else {
                    numInColumns.add(columnElement);
                }
            }
        }
        return true;
    }

    public boolean isValidBox(String[][] board,int start,int end){
        HashSet<String> numsInBox = new HashSet<>();
        for(int i = start; i<end;i++){
            for(int j = i; j<end;j++){
                String rowBoxElement = board[i][j];
                String columnBoxElement = board[j][i];
                if((numsInBox.contains(rowBoxElement) && !rowBoxElement.equals(".")) || (numsInBox.contains(columnBoxElement)  && !columnBoxElement.equals("."))){
                    return false;
                } else if (rowBoxElement.equals(columnBoxElement) &&  i!=j && !rowBoxElement.equals(".") && !columnBoxElement.equals(".")) {
                    return false;
                } else {
                    numsInBox.add(rowBoxElement);
                    numsInBox.add(columnBoxElement);
                }
            }
        }
        return true;
    }

    public boolean isValidBoxs(String[][] board){
        String[][] newBoard = new String[3][3];
        int l = 0;
        while (l<9){
            int k = 0;
            while (k<9){
                for(int i=0;i<3;i++){
                    for(int j=i;j<3;j++){
                        newBoard[i][j]=board[l+i][j+k];
                        newBoard[j][i]=board[l+j][i+k];
                    }
                }
                if(!isValidBox(newBoard,0,3)){
                    return false;
                }
                for(int i=0;i<3;i++){
                    for(int j=i;j<3;j++){
                        newBoard[i][j]=board[i+k][j+l];
                        newBoard[j][i]=board[j+k][i+l];
                    }
                }
                if(!isValidBox(newBoard,0,3)){
                    return false;
                }
                k+=3;
            }
            l+=3;
        }
        return true;
    }
    public boolean isValidSudoku(String[][] board) {
        boolean isValidRowsAndColumns = isValidRowsAndColumns(board);
        boolean isValidBoxs = isValidBoxs(board);
        return isValidRowsAndColumns && isValidBoxs;
    }
}
public class IsValidSudoku {
    public static void main(String[] args) {
        SolutionIVS  sol = new SolutionIVS();
        String[][] board={{"3",".",".",".",".","4",".",".","."},
                          {".",".",".",".","1",".","8",".","."},
                          {".","7","2",".",".",".",".",".","."},
                          {".",".","5",".",".",".",".",".","."},
                          {".","4",".",".",".",".",".",".","."},
                          {".",".",".",".",".",".","3",".","."},
                          {".",".",".",".",".",".",".",".","1"},
                          {"1","3",".",".",".","5",".",".","."},
                          {".",".",".",".","5",".",".","2","."}
        };
        System.out.println(sol.isValidSudoku(board));
    }

}
