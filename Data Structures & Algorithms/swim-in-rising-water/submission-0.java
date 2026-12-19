class Solution {
    public int swimInWater(int[][] grid) {
        int n=grid.length;
        boolean[][] vis=new boolean[n][n];
        PriorityQueue<int[]> pq=new PriorityQueue<>(
            (a,b)->Integer.compare(a[0],b[0])
        );
        pq.offer(new int[]{grid[0][0],0,0});
        int[][] dir={
            {1,0},{-1,0},{0,1},{0,-1}
        };
        while(!pq.isEmpty()){
            int[] curr=pq.poll();
            int time=curr[0];
            int r=curr[1];
            int c=curr[2];
            if(vis[r][c]){
                continue;
            }
            vis[r][c]=true;
            if(r==n-1 && c==n-1){
                return time;
            }
            for(int[] d:dir){
                int nr=r+d[0];
                int nc=c+d[1];
                if(nr>=0 && nr<n && nc>=0 && nc<n && !vis[nr][nc]){
                    int newTime=Math.max(time,grid[nr][nc]);
                    pq.offer(new int[]{newTime,nr,nc});
                }
            }
        }
        return -1;
    }
}
