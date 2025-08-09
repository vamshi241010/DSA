class SolutionBackTracking {
    public static boolean helper(int [][] grid,int row,int col,int num){  
        int n=grid.length;
        if(grid[row][col]==n*n-1)return true;
        int i,j; 
     //2up 1 right 
     i = row-2;
     j = col+1;
     if(i>=0 && i<n && j>=0 && j<n && grid[i][j]==num+1)return helper(grid,i,j,num+1); 
     //2up 1 left
     i = row-2;
     j = col-1;
     if(i>=0 && i<n && j>=0 && j<n && grid[i][j]==num+1)return helper(grid,i,j,num+1); 
      //2down 1 right 
     i = row+2;
     j = col+1;
     if(i>=0 && i<n && j>=0 && j<n && grid[i][j]==num+1)return helper(grid,i,j,num+1); 
    //2down 1 left
     i = row+2;
     j = col-1;
     if(i>=0 && i<n && j>=0 && j<n && grid[i][j]==num+1)return helper(grid,i,j,num+1); 
     //2right 1 up
     i=row-1;
     j=col+2;
     if(i>=0 && i<n && j>=0 && j<n && grid[i][j]==num+1)return helper(grid,i,j,num+1);
     //2right 1 down
     i=row+1;
      j=col+2;
     if(i>=0 && i<n && j>=0 && j<n && grid[i][j]==num+1)return helper(grid,i,j,num+1);   
      //2left 1 up
     i=row-1;
     j=col-2;
     if(i>=0 && i<n && j>=0 && j<n && grid[i][j]==num+1)return helper(grid,i,j,num+1);
     //2left 1 down
      i=row+1;
     j=col-2;
    if(i>=0 && i<n && j>=0 && j<n && grid[i][j]==num+1)return helper(grid,i,j,num+1);   
    return false;
    }
    public boolean checkValidGrid(int[][] grid) {
        if(grid[0][0]!=0)return false;
     return helper(grid,0,0,0);   
    }
    public static void main(String[] args) {
        int [][] grid = {{0,11,16,5,20},{17,4,19,10,15},{12,1,8,21,6},{3,18,23,14,9},{24,13,2,7,22}};
        if(helper(grid,0,0,0)){
            System.out.println("true");
        }
        else{
            System.out.println(false);
        }
    }
}