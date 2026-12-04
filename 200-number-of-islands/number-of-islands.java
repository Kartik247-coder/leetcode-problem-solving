class Solution {
    public static void dfs(char[][] arr,int i,int j,boolean[][] vis){
        int m=arr.length;
        int n=arr[0].length;

        vis[i][j]=true;

        //top
        if(i>0 && arr[i-1][j]=='1' && !vis[i-1][j]){
            dfs(arr,i-1,j,vis);
        }

        //down
        if(i<m-1 && arr[i+1][j]=='1' && !vis[i+1][j]){
            dfs(arr,i+1,j,vis);
        }


        //right
        if(j+1<n && arr[i][j+1]=='1' && !vis[i][j+1]){
            dfs(arr,i,j+1,vis);
        }


        //left
        if(j>0 && arr[i][j-1]=='1' && !vis[i][j-1]){
            dfs(arr,i,j-1,vis);
        }

        return;
    }
    public int numIslands(char[][] grid) {
        int m=grid.length;
        int n=grid[0].length;

        int count=0;

        boolean[][]vis=new boolean[m][n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1' && !vis[i][j]){
                     dfs(grid,i,j,vis);
                     count++;
                }
            }
        }
        return count;
    }
}