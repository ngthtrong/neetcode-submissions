class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int rs = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1'){
                    signal(grid, i, j);
                    rs++;
                }
            }
        }
        return rs;
    }
    public void signal(char[][] grid, int r, int c) {
        int m = grid.length;
        int n = grid[0].length;
        if(r < 0 || r >= m || c < 0 || c >= n || grid[r][c] == '0') return;
        
        grid[r][c] = '0';

        signal(grid, r + 1, c);
        signal(grid, r - 1, c);
        signal(grid, r, c + 1);
        signal(grid, r, c - 1);
    }
}