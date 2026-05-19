package Graph;

public class Main {

    public static void main(String[] args){
        GraphList GL = new GraphList(6);

        GL.addEdge(1,2);
        GL.addEdge(1,3);
        GL.addEdge(2,4);
        GL.addEdge(2,5);
        GL.addEdge(3,4);
        GL.addEdge(4,5);



        //GL.addEdge(4,5);

        GL.printGraph();

        System.out.println("BFS Traversal");
        GL.bfs(1);

        System.out.println("DFS Traversal");
        boolean[] visited = new boolean[6];
        GL.dfs(1, visited);

        System.out.println("Total Edges: "+GL.countEdges());
        System.out.println("Total Vertices: "+GL.countEdges());

        System.out.print("Check Edge Exists: "+ GL.checkEdge(2,4));

        System.out.println("Degree of Vertex: "+GL.degreeVertex(1));
        GL.findIsolatedNodes();
    }
}
