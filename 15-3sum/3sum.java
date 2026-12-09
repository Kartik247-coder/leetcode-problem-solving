class Solution {
    public List<List<Integer>> threeSum(int[] arr) {
        int n=arr.length;

        Arrays.sort(arr);

        List<List<Integer>> ans=new ArrayList<>();

        int i=0,j=0;

        for(int t=0;t<n-2;t++){
            if(t > 0 && arr[t] == arr[t-1]) continue;
            int left=t+1;
            int right=n-1;
            int sum=-arr[t];

            while(left<right){

               int s=arr[left]+arr[right];

               if(s==sum){
                 List<Integer> list=new ArrayList<>();
                 list.add(arr[t]);
                 list.add(arr[left]);
                 list.add(arr[right]);
                 ans.add(new ArrayList<>(list));
                 left++;
                 right--;

                  while(left<right && arr[left]==arr[left-1]){
                     left++;
                  }
                  while(right>left && arr[right]==arr[right+1]){
                    right--;
                  }

                }

               else if(s<sum) left++;
               else right--;

            }
            
        }
        return ans;
    }
}