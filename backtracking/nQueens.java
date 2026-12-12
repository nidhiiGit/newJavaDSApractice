public class nQueens{
    public static boolean isSafe(char board[][], int row, int col){
        //up
        for(int i=row-1; i>=0; i--){
            if(board[i][col]=='Q'){
                return false;
            }
        }

        //left diagonal
        for(int i=row-1, j=col-1; i>=0 && j>=0; i-- ,j--){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        //right diagonal
        for(int i=row-1, j=col+1; i>=0 && j<board.length; i--, j++){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        //no down checking is needed because we are placing the queens row wise starting from top.
        return true;
    }

    public static void printBoard(char board[][]){
        System.out.println("_________chessboard________________");
        for(int i=0; i<board.length; i++){
            for(int j=0; j<board.length; j++){
                System.out.print(board[i][j]+ " ");
            }
            System.out.println();
        }
    }

    public static void totalNqueens(char board[][], int row){
        if(row==board.length){
            printBoard(board);
            return;
        }

        for(int j=0; j<board.length; j++){
            if(isSafe(board,row,j)){
                board[row][j]='Q';
                totalNqueens(board, row+1);
                board[row][j]= 'X';
            }
        }
    }

    public static void main(String args[]){
        int n=4;
        char board[][]= new char[n][n];

        for(int i=0; i<board.length; i++){
            for(int j=0; j<board.length; j++){
                board[i][j]='X';
            }
        }
        
        totalNqueens(board,0);
    }
}