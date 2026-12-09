class Solution {
    public int[] answerQueries(int[] arr, int[] queries) {
        int n=arr.length;
        int m=queries.length;
        Arrays.sort(arr);

        int[] pre=new int[n];

        pre[0]=arr[0];

        for(int i=1;i<n;i++){
            pre[i]=pre[i-1]+arr[i];
        }

        int[] ans=new int[m];
      
        for(int i=0;i<m;i++){
            int target=queries[i];
            int lo=0,hi=n-1;

            while(lo<=hi){
                int mid=lo+(hi-lo)/2;
                if(pre[mid]>target)hi=mid-1;
                else{
                    ans[i]=Math.max(mid+1,ans[i]);
                    lo=mid+1;
                }
            }
        }
        return ans;
    }
}