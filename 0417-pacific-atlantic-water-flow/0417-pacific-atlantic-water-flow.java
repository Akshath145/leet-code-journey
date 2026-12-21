
class Solution {

    int[] dr = {-1, 1, 0, 0};
    int[] dc = {0, 0, -1, 1};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        int rows = heights.length;
        int cols = heights[0].length;

        List<List<Integer>> ans = new ArrayList<>();

        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];

        // Pacific Ocean
        for (int i = 0; i < rows; i++) {
            dfs(heights, i, 0, pacific);
            dfs(heights, i, cols - 1, atlantic);
        }

        // Atlantic Ocean
        for (int j = 0; j < cols; j++) {
            dfs(heights, 0, j, pacific);
            dfs(heights, rows - 1, j, atlantic);
        }

        // Find cells that can reach both oceans
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (pacific[i][j] && atlantic[i][j]) {

                    ans.add(Arrays.asList(i, j));
                }
            }
        }

        return ans;
    }

    void dfs(int[][] heights, int r, int c, boolean[][] visited) {

        if (visited[r][c])
            return;

        visited[r][c] = true;

        for (int k = 0; k < 4; k++) {

            int nr = r + dr[k];
            int nc = c + dc[k];

            if (nr >= 0 && nc >= 0 &&
                nr < heights.length &&
                nc < heights[0].length &&
                heights[nr][nc] >= heights[r][c]) {

                dfs(heights, nr, nc, visited);
            }
        }
    }
}

