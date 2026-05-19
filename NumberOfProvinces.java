package Graph;

public class NumberOfProvinces {

    public static void main(String[] args){
        NumberOfProvinces find = new NumberOfProvinces();
        int[][] graph = {
                {1,1,0},
                {1,1,0},
                {0,0,1}
        };
        int result = find.findProvinces(graph);
        System.out.println("Number of Proviences: "+ result);

    }

    public int findProvinces(int[][] graph){
        int provinces =0;
        int n = graph.length;
        boolean[] visited = new boolean[n];

        for(int i =0; i<n;i++){
            if(!visited[i]){
                provinces++;
                dfs(graph,visited,i);
            }
        }

        return provinces;
    }

    private void dfs(int[][] graph, boolean[] visited, int node) {
        visited[node] = true;
        for(int neighbour =0; neighbour<graph.length; neighbour++){
            if(graph[node][neighbour] ==1 && !visited[neighbour]){
                dfs(graph, visited, neighbour);
            }
        }
    }
}
