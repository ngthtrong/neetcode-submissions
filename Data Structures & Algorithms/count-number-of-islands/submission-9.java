class Solution {
    public void signal(char[][] grid, int r, int c, int m, int n) {
        if (grid[r][c] == '0' || grid[r][c] == '#') {
            return;
        }
        grid[r][c] = '#';

        if (r > 0) {
            signal(grid, r - 1, c, m, n);
        }
    
        if (r < m) {
            signal(grid, r + 1, c, m, n);
        }
        if (c > 0) {
            signal(grid, r, c - 1, m, n);
        }
        if (c < n) {
            signal(grid, r, c + 1, m, n);
        }
    }
    public int numIslands(char[][] grid) {
        int rs = 0;
        int m = grid.length;
        int n = grid[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '0' || grid[i][j] == '#')
                    continue;
                signal(grid, i, j, m - 1, n - 1);
                rs++;
            }
        }
        return rs;
    }
}