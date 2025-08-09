
import java.util.ArrayList;
import java.util.Stack;

public class TopologicalGraphs {
    public static class Edge{
        int src;
        int dest;
        Edge(int s,int d){
            this.src = s;
            this.dest = d;
        }
    }
    public static void topoSort(ArrayList<Edge> graph[],int curr,boolean [] isVisited,Stack<Integer> stack){
        isVisited[curr] = true;

        for(int i =0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);

            if(!isVisited[e.dest]){
                topoSort(graph,e.dest, isVisited, stack);
            }
        }
        stack.push(curr);
    }
    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<Edge>();
        }
        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 1));

        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 1));

        graph[5].add(new Edge(5, 0));
        graph[5].add(new Edge(5, 2));
    }

    public static void main(String[] args) {
        int V = 6;
        ArrayList<Edge> graph[] = new ArrayList[V];
        boolean isVisited[] = new boolean[6];
        Stack<Integer> stack = new Stack<>();
         createGraph(graph);
        for(int i=0;i<V;i++){
            if(!isVisited[i]){
                topoSort(graph, i, isVisited, stack);
            }
        }
        while(!stack.isEmpty()){
            System.out.println(stack.pop());
        }
    }
}
