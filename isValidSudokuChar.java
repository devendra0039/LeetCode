import java.util.HashSet;

public class isValidSudokuChar {
    public boolean isValidRowsAndColumns(char[][] board){
        for(int i=0;i<9;i++){
            HashSet<Character> numInRows = new HashSet<>();
            HashSet<Character>  numInColumns = new HashSet<>();
            for (int j=0;j<9;j++){
                char rowElement=board[i][j];
                char columnElement=board[j][i];
                if(numInRows.contains(rowElement) && rowElement!='.'){
                    return false;
                }else {
                    numInRows.add(rowElement);
                }
                if(numInColumns.contains(columnElement) && columnElement!='.'){
                    return false;
                }else {
                    numInColumns.add(columnElement);
                }
            }
        }
        return true;
    }

    public boolean isValidBox(char[][] board,int start,int end){
        HashSet<Character> numsInBox = new HashSet<>();
        for(int i = start; i<end;i++){
            for(int j = i; j<end;j++){
                char rowBoxElement = board[i][j];
                char columnBoxElement = board[j][i];
                if((numsInBox.contains(rowBoxElement) && rowBoxElement!='.') || (numsInBox.contains(columnBoxElement)  && columnBoxElement!='.')){
                    return false;
                }else {
                    numsInBox.add(rowBoxElement);
                    numsInBox.add(columnBoxElement);
                }
            }
        }
        return true;
    }

    public boolean isValidBoxs(char[][] board){
        char[][] newBoard = new char[3][3];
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

    public boolean isValidSudoku(char[][] board) {
        boolean isValidRowsAndColumns = isValidRowsAndColumns(board);
        boolean isValidBoxs = isValidBoxs(board);
        return isValidRowsAndColumns && isValidBoxs;
    }
}
