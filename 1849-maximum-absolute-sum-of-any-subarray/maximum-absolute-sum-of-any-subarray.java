class Solution {
    public int maxAbsoluteSum(int[] arr) {
        int n=arr.length;

        int minend=arr[0];
        int maxend=arr[0];

        int maxsum=arr[0];
        int minsum=arr[0];

        int res=Math.abs(arr[0]);

        for(int i=1;i<n;i++){
            maxend=Math.max(arr[i],maxend+arr[i]);
            maxsum=Math.max(maxsum,maxend);

            minend=Math.min(arr[i],minend+arr[i]);
            minsum=Math.min(minend,minsum);

            res=Math.max(res,Math.max(Math.abs(maxsum),Math.abs(minsum)));
        }
        return res;
    }
}