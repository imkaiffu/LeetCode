class Solution {
    public int countUnguarded(int m, int n, int[][] guards, int[][] walls) {
        int[][] grid = new int[m][n];

        for (int[] guard : guards) {
            grid[guard[0]][guard[1]] = 1;
        }

        for (int[] wall : walls) {
            grid[wall[0]][wall[1]] = 1;
        }

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        for (int[] guard : guards) {
            for (int d = 0; d < 4; d++) {
                int r = guard[0] + dr[d];
                int c = guard[1] + dc[d];

                while (r >= 0 && r < m && c >= 0 && c < n && grid[r][c] != 1) {
                    grid[r][c] = 2;
                    r += dr[d];
                    c += dc[d];
                }
            }
        }

        int unguarded = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    unguarded++;
                }
            }
        }

        return unguarded;
    }
}