class Solution {
    public static boolean ans;
    public static void bfs(int[][]arr,int i,int[] vis){
        vis[i]=0;
        Queue<Integer> q=new LinkedList<>();
        q.add(i);

        while(!q.isEmpty()){
            int front=q.remove();
            int color=vis[front];

            for(int ele:arr[front]){
                if(vis[ele]==color){
                    ans=false;
                    return;
                }
                if(vis[ele]==-1){
                    q.add(ele);
                    vis[ele]=1-color;
                }
                
            }
        }
        return;
    }
    public boolean isBipartite(int[][] arr) {
        ans=true;
        int m=arr.length;
        int n=arr[0].length;

        int[] vis=new int[m];
        Arrays.fill(vis,-1);

        for(int i=0;i<m;i++){
            if(ans==false) return ans;
            if(vis[i]==-1){
                bfs(arr,i,vis);
            }
        }

        return ans;
    }
}