class Solution {
    public static void bfs(List<List<Integer>> list,int i,boolean[]vis){
        vis[i]=true;
        Queue<Integer> q=new LinkedList<>();
        q.add(i);
        while(!q.isEmpty()){
            int curr=q.remove();
            int n=list.get(curr).size();
            for(int j=0;j<n;j++){
                int ele=list.get(curr).get(j);
                if(!vis[ele]){
                    q.add(ele);
                    vis[ele]=true;
                }
            }
        }
        return;

    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();

        boolean[] vis=new boolean[n];

        bfs(rooms,0,vis);

        for(int i=0;i<n;i++){
            if(!vis[i]) return false;
        }

        return true;
    }
}