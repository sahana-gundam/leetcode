class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        return count(grid,m,n) + count(reverseRows(grid,m),m,n);
    }
    private int count(int[][] grid,int  m,int n){
        int[][] dp = new int[m][n];
        int total =0;
        for(int r=m-1;r>=0;r--){
            for(int c=0;c<n;c++){
                if(grid[r][c]==0) continue;
                if(r==m-1 || c==0 || c==n-1){
                    dp[r][c] =1;
                }else{
                    dp[r][c] = 1 + Math.min(dp[r+1][c],Math.min(dp[r+1][c-1],dp[r+1][c+1]));
                }
                total += dp[r][c]-1;
            }
        }
        return total;
    }
    private int[][] reverseRows(int[][] grid,int m){
        int[][] reversed = new int[m][];
        for(int i=0;i<m;i++){
            reversed[i] = grid[m-1-i];
        }
        return reversed;
    }
}