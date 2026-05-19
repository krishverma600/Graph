package Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class GraphList {

    int vertices;
    ArrayList<ArrayList<Integer>> graph;

    GraphList(int vertices){
        this.vertices = vertices;

        graph = new ArrayList<>();

        for(int i=0; i<vertices;i++){
            graph.add(new ArrayList<>());
        }
    }

    void addEdge(int source, int destination){
        graph.get(source).add(destination);
        graph.get(destination).add(source);

    }
    public int countEdges(){
        int count = 0;
        for(int i=0; i<vertices; i++){
            count += graph.get(i).size();
        }
        return count/2;
    }

    void printGraph(){
        for(int i =1; i<vertices;i++){
            System.out.print(i+" -> ");

            for(Integer node: graph.get(i)){
                System.out.print(node+" ");
            }
            System.out.println();
        }

    }
    public int totalVertices(){
        return vertices;
    }

    boolean checkEdge(int source, int destination){
        if(graph.get(source).contains(destination)){
            return true;
        }
        return false;

    }

    public boolean findIsolatedNodes(){
        for(int i=0; i<vertices; i++){
            if(graph.get(i).isEmpty()){
                System.out.println(i + " Is Isolated");
                return true;
            }
        }
        return false;
    }

    public int degreeVertex(int vertex){

        return graph.get(vertex).size();
    }

    void bfs(int start){
        boolean[] visited = new boolean[vertices];

        Queue<Integer> queue = new LinkedList<>();
        visited[start] = true;
        queue.offer(start);

        while(!queue.isEmpty()){
            int node = queue.poll();
            System.out.println(node+ " ");

            for(int neighbour : graph.get(node)){
                if(!visited[neighbour]){
                    visited[neighbour] = true;
                    queue.offer(neighbour);
                }
            }
        }

    }
    void dfs(int node, boolean[] visited){
        visited[node] = true;
        System.out.println(node + " ");

        for(int neighbour : graph.get(node)){
            if(!visited[neighbour]){
                dfs(neighbour,visited);
            }
        }
    }
}
