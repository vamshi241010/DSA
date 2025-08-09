import java.util.ArrayList;

public class AllPathsGraphs {

    private static void dfs(ArrayList<Edge>[] graph, int curr, boolean[] visited,String path,int target) {
        if(curr==target){
            //path+=curr;
            System.out.println(path);
            return;
        }
        if(visited[curr])return;
       for(int i=0;i<graph[curr].size();i++){
        Edge e = graph[curr].get(i);
       if(!visited[e.dest]){
        visited[curr] = true;
        dfs(graph,e.dest, visited, path + e.dest, target);
        visited[curr] = false;
       }
       }

    }
    public static class Edge{
        int src;
        int dest;
        Edge(int s,int d){
            this.src = s;
            this.dest = d;
        }
    }
    private static void createGraph(ArrayList<Edge>[] graph) {
       for(int i=0;i<graph.length;i++){
        graph[i] = new ArrayList<>();
       }
       graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

         graph[1].add(new Edge(1, 0));
          graph[1].add(new Edge(1, 3));

           graph[2].add(new Edge(2, 0));
            graph[2].add(new Edge(2, 4));

             graph[3].add(new Edge(3, 1));
              graph[3].add(new Edge(3, 4));
               graph[3].add(new Edge(3, 5));

                graph[4].add(new Edge(4, 2));
                 graph[4].add(new Edge(4, 3));
                  graph[4].add(new Edge(4, 5));

                   graph[5].add(new Edge(5, 3));
                    graph[5].add(new Edge(5, 4));
                     graph[5].add(new Edge(5, 6));

                      graph[6].add(new Edge(6, 5));
    }
    public static void main(String[] args) {
       ArrayList<Edge> graph[] = new ArrayList[7];
       createGraph(graph); 
       boolean isVisited[] = new boolean[7];
       int target = 5;
       dfs(graph,0,isVisited,"0",target);
    }
}
