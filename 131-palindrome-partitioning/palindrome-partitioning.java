class Solution {
    public static List<List<String>> ans;
    public static boolean isPalindrom(String s,int i,int j){
        while(i<=j){
            if(s.charAt(i)==s.charAt(j)){
                i++;
                j--;
            }
            else return false;
        }
        return true;
    }
    public static void dfs(String s ,int start,List<String> list){
        int n=s.length();
        if(start>=n){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int end=start;end<n;end++){
          if(isPalindrom(s,start,end)){
            list.add(s.substring(start,end+1));
            dfs(s,end+1,list);
            list.remove(list.size()-1);
          }
        }
        return;
    }
    public List<List<String>> partition(String s) {
        ans=new ArrayList<>();
        dfs(s,0,new ArrayList<>());
        return ans;
    }
}