class Solution {
    public int solution(int[][] grid) {
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        int bong = 0;
        boolean ok = true;

        for (int i=0; i<grid.length; i++){
            for (int j=0; j<grid[0].length; j++) {
                ok = true;
                for (int k=0; k<4; k++) {
                    int nr = i + dr[k];
                    int nc = j + dc[k];

                    if (nr < 0 || nr >= grid.length || nc < 0 || nc >= grid[0].length) {
                        continue;
                    }

                    if (grid[i][j] <= grid[nr][nc]) {
                        ok = false;
                        break;
                    }
                }

                if (ok) {
                    bong++;
                }
            }
        }

        return bong;
    }
}
