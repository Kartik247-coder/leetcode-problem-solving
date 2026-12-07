
class Solution {
    public List<List<Integer>> generate(int n) {
        List<List<Integer>> ans=new ArrayList<>();

        for(int i=1;i<=n;i++){
           List<Integer> list=new ArrayList<>();
           for(int j=1;j<=i;j++){
            if(i==1 || j==1 || j==i) list.add(1);
            else{
                list.add(ans.get(i-2).get(j-2)+ans.get(i-2).get(j-1));
            }
           }
           ans.add(list);
        }
        return ans;
    }
}
