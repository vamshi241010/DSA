class SudukoSolver2{
    static int check = 0;
   public static boolean isValid(char [][]board,int row,int col,char num){
          
   //check row
   for(int j=0;j<9;j++){
   if(board[row][j]==num)return false;
     }
    //check col
     for(int i=0;i<9;i++){
      if(board[i][col]==num)return false;
      }
    //check 3*3 matrix
     int sRow=row/3*3;
     int sCol=col/3*3; 
     for(int i=sRow;i<sRow+3;i++){
    for(int j=sCol;j<sCol+3;j++){ 
      if(board[i][j]==num)return false;
        }
   }
    return true;
   }
    public static void solve(char [][]board,int row,int col){
        if(row==9){
           check = 1;
            return;
        }
        if(board[row][col]!='.'){
            if(col!=8) solve(board,row,col+1);
            else solve(board,row+1,0);
        }
        else{
            for(char ch='1';ch<='9';ch++){
                if(isValid(board,row,col,ch)){
                    board[row][col] = ch;
              if(col!=8) solve(board,row,col+1);
              else solve(board,row+1,0);
              if(check==1)return;
               board[row][col] = '.';
                } 
            }
        }
    }
    public static void solveSudoku(char[][] board) {
        solve(board,0,0);
        check = 0;
    }
    public static void main(String[] args) {
        char board[][] = {
            {'.', '.', '3', '.', '.', '.', '.', '1', '5'},
            {'1', '.', '6', '3', '5', '.', '7', '.', '.'},
            {'.', '7', '8', '.', '.', '.', '.', '6', '.'},
            {'9', '3', '5', '2', '.', '.', '6', '8', '1'},
            {'6', '8', '4', '.', '.', '3', '2', '.', '7'},
            {'7', '1', '2', '.', '.', '6', '.', '.', '.'},
            {'3', '6', '9', '.', '.', '.', '.', '7', '.'},
            {'.', '.', '1', '.', '3', '2', '9', '.', '6'},
            {'4', '2', '7', '.', '.', '.', '8', '.', '.'}
        };
        solveSudoku(board);
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}