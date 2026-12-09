class Solution {
    public int minSubArrayLen(int target, int[] arr) {
        int n=arr.length;

        int i=0,j=0;
        int sum=0;
        int ans=Integer.MAX_VALUE;

        while(j<n && sum<target){
            sum+=arr[j];
            j++;
        }
        j--;
        

        while(j<n && i<n){
            int length=j-i+1;
            if(sum>=target) ans=Math.min(ans,length);
            sum-=arr[i];
            i++;
            j++;
            while(j<n && sum<target){
                sum+=arr[j];
                j++;
            }
            j--;
        }
        if(ans==Integer.MAX_VALUE) return 0;
        else return ans;
    }
}