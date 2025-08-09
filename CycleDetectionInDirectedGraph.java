
import java.util.ArrayList;

public class CycleDetectionInDirectedGraph {
    public static class Edge{
        int src;
        int dest;
        Edge(int s,int d){
            this.src = s;
            this.dest = d;
        }
    }
    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<Edge>();
        }
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));

        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 0));
    }
    public static boolean cycle(ArrayList<Edge> graph[],boolean isVisited[],int curr,boolean rec[]){
        isVisited[curr] = true;
        rec[curr] = true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            if(rec[e.dest])return true;
            else if(!isVisited[e.dest]){
                if(cycle(graph, isVisited,e.dest, rec)) return true;
            }
        }
        rec[curr] = false;
        return false;
    }
    public static void main(String[] args) {
        int V = 4;
        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);
        boolean isVisited[] = new boolean[V];
         boolean rec[] = new boolean[V];
         for(int i=0;i<V;i++){
            if(!isVisited[i]){
                boolean iscycle = cycle(graph,isVisited,0,rec);
            if(iscycle){ 
                 System.out.println(iscycle);
                 break;
            } 
            }
              
         }
    }
}
