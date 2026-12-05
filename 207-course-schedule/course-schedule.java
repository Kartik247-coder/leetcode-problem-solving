class Solution {
    public boolean canFinish(int n, int[][] arr) {

        int m=arr.length;
       
        
        List<List<Integer>> adj=new ArrayList<>();

        int[] indegree=new int[n];

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<m;i++){
            int a=arr[i][0];
            int b=arr[i][1];
            adj.get(b).add(a);
            indegree[a]++;
        }

        Queue<Integer> q=new LinkedList<>();

        List<Integer> ans=new ArrayList<>();

        for(int i=0;i<n;i++){
            if(indegree[i]==0) q.add(i);
        }

        while(!q.isEmpty()){
            int front=q.remove();
            ans.add(front);

            for(int ele:adj.get(front)){
                indegree[ele]--;
                if(indegree[ele]==0) q.add(ele);
            }
        }
        return ans.size()==n;
    }
}