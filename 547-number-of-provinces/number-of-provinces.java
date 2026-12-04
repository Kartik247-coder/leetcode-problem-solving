class Solution {
    public static void bfs(int[][]arr,int i ,boolean[] vis){
        vis[i]=true;
        Queue<Integer> q=new LinkedList<>();
        q.add(i);
        while(!q.isEmpty()){
            int curr=q.remove();
            for(int t=0;t<arr.length;t++){
                if(arr[curr][t]==1 && !vis[t]){
                    q.add(t);
                    vis[t]=true;
                }
            }
        }
        return;
    }
    public int findCircleNum(int[][] arr) {
        int n=arr.length;
        boolean[] vis=new boolean[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                bfs(arr,i,vis);
                count++;
            }
        }
        return count;
    }
}