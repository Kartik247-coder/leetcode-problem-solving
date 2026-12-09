class Solution {
    public int maxSubarraySumCircular(int[] arr) {
        int n=arr.length;

        int minsum=arr[0];
        int maxsum=arr[0];

        int minend=arr[0];
        int maxend=arr[0];

        int total=arr[0];

        for(int i=1;i<n;i++){
          
            maxend=Math.max(arr[i],arr[i]+maxend);
            maxsum=Math.max(maxsum,maxend);

            minend=Math.min(arr[i],arr[i]+minend);
            minsum=Math.min(minend,minsum);

            total+=arr[i];
        }

        if(maxsum<0) return maxsum;

        return Math.max(maxsum,total-minsum);


    }
}