class Solution {
    public void signal(char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] == '0') {
            return;
        }
        grid[r][c] = '0';




            signal(grid, r - 1, c);


            signal(grid, r + 1, c);


            signal(grid, r, c - 1);


            signal(grid, r, c + 1);

        // if (r > 0) {
        // }
        // if (r < grid.length - 1) {
        // }
        // if (c > 0) {
        // }
        // if (c < grid[0].length - 1) {
        // }
    }
    public int numIslands(char[][] grid) {
        int rs = 0;
        int m = grid.length;
        int n = grid[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '0')
                    continue;
                signal(grid, i, j);
                rs++;
            }
        }
        return rs;
    }
}