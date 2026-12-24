class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        if (target < matrix[0][0] || target > matrix[m - 1][n - 1])
            return false;

        int r = findRow(matrix, target, 0, m - 1);
        return findColumn(matrix[r], target, 0, n - 1);
    }

    public int findRow(int[][] matrix, int target, int t, int b) {
        if (target >= matrix[b][0])
            return b;
        if (target < matrix[t + 1][0])
            return t;
        int m = (b - t) / 2 + t;

        if (target >= matrix[m][0])
            return findRow(matrix, target, m, b);
        else
            return findRow(matrix, target, t, m);
    }
    public boolean findColumn(int[] row, int target, int l, int r) {
        if (l > r)
            return false;

        int m = (r - l) / 2 + l;
        if (target == row[m])
            return true;
        if (target > row[m])
            return findColumn(row, target, m+1, r);
        else
            return findColumn(row, target, l, m-1);
    }
}
