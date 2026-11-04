class Solution {
    int[] r={-1,1,0,0};
    int[] c={0,0,-1,1};
    public int numIslands(char[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int count=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1'){
                    count++;
                    dfs(grid,i,j);
                }
            }
        }
        return count;
    }
    public void dfs(char[][] grid,int i,int j){
        grid[i][j]='0';
        for(int x=0;x<4;x++){
            int nr=i+r[x];
            int nc=j+c[x];
            if(nr>=0 && nr<grid.length && nc>=0 && nc<grid[0].length && grid[nr][nc]=='1'){
                dfs(grid,nr,nc);
            }
        }
    }
}
