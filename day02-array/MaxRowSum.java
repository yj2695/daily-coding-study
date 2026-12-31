class Solution {
    public int solution(int[][] grid) {
        int max = Integer.MIN_VALUE;
        int sum = 0;

        for(int i=0; i<grid.length; i++) {
            sum = 0;
            for (int j=0; j<grid[0].length; j++) {
                sum += grid[i][j];
            }

            if (sum > max) {
                max = sum;
            }
        }

        return max;
    }
}
