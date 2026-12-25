package dfs;

/**
 * 将周围陆地淹没，剩余的陆地就是封顶岛屿
 */
public class ClosedIsland_lc1254 {

    public int closedIsland(int[][] grid) {
        int m = grid.length, n = grid[0].length;

        // 处理上下周围陆地
        for (int i = 0; i < n; i++) {
            dfs(grid, 0, i);
            dfs(grid, m-1, i);
        }

        //处理左右陆地
        for (int i = 1; i < m-1; i++) {
            dfs(grid, i, 0);
            dfs(grid, i, n-1);
        }


        int res = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    res++;
                    dfs(grid, i, j);
                }
            }
        }
        return res;
    }

    private void dfs(int[][] grid, int i, int j) {
        int m = grid.length, n = grid[0].length;
        if (i < 0 || j < 0 || i >= m || j >= n) {
            return;
        }
        if (grid[i][j] == 1) return;

        grid[i][j] = 1;

        // 上
        dfs(grid, i - 1, j);
        // 下
        dfs(grid, i + 1, j);
        // 左
        dfs(grid, i, j - 1);
        // 右
        dfs(grid, i, j + 1);

    }
}
