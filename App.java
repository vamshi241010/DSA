class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
      int n = grid.length;
      int m = grid[0].length;
      int size = n*n;
      int [] count = new int[size+1];
      for(int i=0;i<n;i++){
    for(int j=0;i<n;j++){
        int val = grid[i][j];
        count[val]++; 
…      } 
}
      return ans;
    }
}