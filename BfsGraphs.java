import java.util.ArrayList;
import java.util.Queue;

public class BfsGraphs {
    public static void main(String[] args) {
        int V = 3;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
    
         int n=3;
        //int m=3;
        // ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(1).add(2);
        adj.get(2).add(1);

         adj.get(2).add(3);
        adj.get(3).add(2);
Math.max(1, 2);
         adj.get(1).add(3);
        adj.get(3).add(1);
       bfs(V, adj);
    }

    private static void bfs(int V, ArrayList<ArrayList<Integer>> adj) {
     ArrayList<Integer> bfs = new ArrayList<>();
     boolean vis[] = new boolean[V+1];
     Queue<Integer> q = new java.util.LinkedList<>();
     q.add(2);
     vis[2] = true;

     while(!q.isEmpty()){
        int node = q.poll();
        bfs.add(node);
        for(int i=0;i<adj.get(node).size();i++){
            if(!vis[adj.get(node).get(i)]){
                vis[adj.get(node).get(i)] = true;
                q.add(adj.get(node).get(i));
            }
        }
     }
     System.out.println(bfs);
    }
}
