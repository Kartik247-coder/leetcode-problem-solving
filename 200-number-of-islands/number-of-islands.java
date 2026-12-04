class Solution {
    public static class Pair{
        int row;
        int col;
        Pair(int row,int col){
            this.row=row;
            this.col=col;
        }
    }
    public static void bfs(char[][] arr,int i,int j,boolean[][]vis){
        int m=arr.length;
        int n=arr[0].length;

        vis[i][j]=true;
        Queue<Pair> q=new LinkedList<>();
        q.add(new Pair(i,j));

        while(!q.isEmpty()){
            Pair front=q.remove();

            int row=front.row;
            int col=front.col;
            
            //up
            if(row>0 && arr[row-1][col]=='1' && !vis[row-1][col]){
                q.add(new Pair(row-1,col));
                vis[row-1][col]=true;
            }

            //down
            if(row<m-1 && arr[row+1][col]=='1' && !vis[row+1][col]){
                q.add(new Pair(row+1,col));
                vis[row+1][col]=true;
            }

            //left
            if(col>0 && arr[row][col-1]=='1' && !vis[row][col-1]){
                q.add(new Pair(row,col-1));
                vis[row][col-1]=true;
            }

            //right
            if(col<n-1 && arr[row][col+1]=='1' && !vis[row][col+1]){
                q.add(new Pair(row,col+1));
                vis[row][col+1]=true;
            }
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
                     bfs(grid,i,j,vis);
                     count++;
                }
            }
        }
        return count;
    }
}