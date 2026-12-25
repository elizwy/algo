package dfs;

/**
 * 1. 先判断岛2是否在岛1处处于海洋地带，如果是的话，那就是该片岛不符合要求
 */
public class CountSubIslands_lc1905 {
    public int countSubIslands(int[][] grid1, int[][] grid2) {
        int m=grid1.length,n=grid1[0].length;
        for (int i=0;i<m;i++){
            for (int j = 0; j < n; j++) {
                if(grid1[i][j] ==0 && grid2[i][j] ==1){
                    // 沉没这片岛屿
                    dfs(grid2,i,j);
                }
            }
        }

        int count=0;
        for (int i=0;i<m;i++){
            for (int j = 0; j < n; j++) {
                if(grid2[i][j] ==1){
                    // 沉没这片岛屿
                    dfs(grid2,i,j);
                    count++;
                }
            }
        }
        return count;

    }

    private void dfs(int[][] grid2, int i, int j) {
        int m=grid2.length,n=grid2[0].length;
        if(i<0 || i>=m || j<0 || j>=n ){
            return;
        }
        if(grid2[i][j] ==0) return;
        grid2[i][j] =0;

        dfs(grid2,i-1,j);
        dfs(grid2,i+1,j);
        dfs(grid2,i,j-1);
        dfs(grid2,i,j+1);

    }
}
