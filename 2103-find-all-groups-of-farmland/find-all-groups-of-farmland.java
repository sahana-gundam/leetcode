class Solution {
    private int maxR,maxC;
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> res = new ArrayList<>();
        for(int r=0;r<m;r++){
            for(int c=0;c<n;c++){
                if(land[r][c]==1){
                     maxR = r;
                    maxC= c;
                    dfs(land,r,c);
                    res.add(new int[]{r,c,maxR,maxC});
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
    private void dfs(int[][] land,int r , int c){
        if(r<0 || r>= land.length || c<0 || c>=land[0].length || land[r][c]==0){
            return;
        }
        land[r][c] =0;
        maxR = Math.max(maxR,r);
        maxC = Math.max(maxC,c);
        dfs(land,r+1,c);
        dfs(land,r-1,c);
        dfs(land,r,c+1);
        dfs(land,r,c-1);

    }
}