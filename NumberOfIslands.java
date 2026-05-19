package Graph;

import java.util.LinkedList;
import java.util.Queue;

public class NumberOfIslands {

    public static void main(String[] args) {
        NumberOfIslands island = new NumberOfIslands();

        int[][] grid = {
                {1, 1, 1, 1, 0},
                {1, 1, 0, 1, 0},
                {1, 1, 0, 0, 0},
                {0, 0, 0, 0, 0}
        };

        int result = island.noIsland(grid);
        System.out.print(result);
    }

    public int noIsland(int[][] grid){

        int island=0;
        int rows = grid.length;
        int columns = grid[0].length;

        boolean[][] visited = new boolean[rows][columns];
        for(int r=0; r<rows;r++){
            for(int c=0; c<columns;c++){
                if(grid[r][c]==1 && !visited[r][c]){
                    island++;
                    bfs(grid,r,c,visited);
                }
            }
        }
        return island;

    }

    private void bfs(int[][] grid, int row, int column, boolean[][] visited) {
        int rows = grid.length;
        int columns = grid[0].length;

        Queue<int[]> queue = new LinkedList<>();
        visited[row][column] = true;
        queue.offer(new int[]{row,column});
        int[] dr = {-1,1,0,0};
        int[] dc = {0,0,-1,1};

        while(!queue.isEmpty()){

            int[] current = queue.poll();

            int r = current[0];
            int c = current[1];

            for(int i =0; i<4; i++){
                int nr = r + dr[i];
                int nc = c + dc[i];

                if(nr>=0 && nc >= 0 && nr<rows && nc<columns
                && grid[nr][nc]==1 && !visited[nr][nc]){
                    visited[nr][nc] = true;
                    queue.offer(new int[]{nr,nc});
                }

            }


        }


    }


}
