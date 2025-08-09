public class RateInDeadMazeBackTrackingFourTracking {
    public static void main(String[] args) {
         int rows = 3;
        int cols = 4;
        boolean [][] isVisited = new boolean[rows][cols];
         int [][] maze= {{1,0,1,1},
                         {1,1,1,1},
                         {1,1,0,1}};
        print(0,0,rows-1,cols-1,"",isVisited,maze);
    }
     private static void print(int sr, int sc, int er, int ec,String s,boolean [][] isVisited,int [][] maze) {
        if(sr<0 || sc<0)return;
        if(sr>er || sc>ec )return;
         if(maze[sr][sc]==0)return;
         if(isVisited[sr][sc]==true)return;//v imp
        if(sr==er&&sc==ec){
            System.out.println(s);
        }  
        
        isVisited[sr][sc] = true;
            //go down
            print(sr+1, sc, er, ec, s+"D",isVisited,maze);
            //go right
            print(sr, sc+1, er, ec, s+"R",isVisited,maze);
            //go left
            print(sr, sc-1, er, ec, s+"L",isVisited, maze);
            //go up
            print(sr-1, sc, er, ec, s+"U",isVisited, maze);
            isVisited[sr][sc] = false;
    }
}
