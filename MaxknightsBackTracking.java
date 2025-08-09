public class MaxknightsBackTracking {
    static int max = -1;
    public static boolean isSafe(char [][]grid,int row,int col){
        int n=grid.length; 
         int i,j; 
     //2up 1 right 
     i = row-2;
     j = col+1;
     if(i>=0 && i<n && j>=0 && j<n && grid[i][j]=='K')return false;
     //2up 1 left
     i = row-2;
     j = col-1;
     if(i>=0 && i<n && j>=0 && j<n && grid[i][j]=='K')return false;
      //2down 1 right 
     i = row+2;
     j = col+1;
     if(i>=0 && i<n && j>=0 && j<n && grid[i][j]=='K')return false;
    //2down 1 left
     i = row+2;
     j = col-1;
     if(i>=0 && i<n && j>=0 && j<n && grid[i][j]=='K')return false; 
     //2right 1 up
     i=row-1;
     j=col+2;
     if(i>=0 && i<n && j>=0 && j<n && grid[i][j]=='K')return false;
     //2right 1 down
     i=row+1;
      j=col+2;
     if(i>=0 && i<n && j>=0 && j<n && grid[i][j]=='K')return false;   
      //2left 1 up
     i=row-1;
     j=col-2;
     if(i>=0 && i<n && j>=0 && j<n && grid[i][j]=='K')return false;
     //2left 1 down
      i=row+1;
     j=col-2;
    if(i>=0 && i<n && j>=0 && j<n && grid[i][j]=='K')return false;   
    return true;
    }
    public static void helper(char [][]grid,int row,int col,int num){
        int n = grid.length;
        if(row==n){
            if(num==8){
                for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
              System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
            }
        max = Math.max(max, num);
        return;
        }
        else if(isSafe(grid, row, col)){
            grid[row][col] = 'K';
            if(col!=n-1){
                helper(grid, row, col+1, num+1);
            }
            else{
                helper(grid, row+1, 0, num+1);
            }
            grid[row][col] = 'x';
        }
      
            if(col!=n-1){
                helper(grid, row, col+1, num);
            }
            else{
                helper(grid, row+1, 0, num);
            }
    }
    public static void main(String[] args) {
         int n= 6;
        char[][] grid = new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                grid[i][j] = 'x';
            }
        }
        helper(grid, 0, 0, 0);
        System.out.println(max);
    }
}
