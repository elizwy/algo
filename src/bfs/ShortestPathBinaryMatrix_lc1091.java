package bfs;


import java.util.LinkedList;
import java.util.Queue;

public class ShortestPathBinaryMatrix_lc1091 {
    public int shortestPathBinaryMatrix(int[][] grid) {
        Queue<int[]> queue = new LinkedList<>();
        int m=grid.length,n=grid[0].length;
        boolean[][] visited = new boolean[m][n];
        queue.offer(new int[]{0,0});
        visited[0][0] =true;
        int step=0;
        int[][] direct = new int[][]{
                {-1,0},{1,0},{0,-1},{0,1},{-1,-1},{1,1},{-1,1},{1,-1}
        };
        while(!queue.isEmpty()){
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] node= queue.poll();
                int x = node[0];
                int y = node[1];
                if(x==n-1 && y == n-1){
                    return step;
                }

                for(int[] dir : direct){
                    int nx = dir[0] + x;
                    int ny = dir[1] + y;
                    if(nx<0||nx>=m||ny<0||ny>=n){
                        continue;
                    }
                    if(grid[nx][ny] ==0 || visited[nx][ny] == true){
                        continue;
                    }
                    queue.offer(new int[]{nx,ny});
                    visited[nx][ny] = true;
                }
            }


            step++;

        }
        return -1;
    }
}
