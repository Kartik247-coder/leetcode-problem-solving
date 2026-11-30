class Solution {
    public static List<String> list;
    public static void find(int n,int open,int close,String ans){
        if(open>n || close>n) return;
        if(open==n && close==n){
            list.add(ans);
            return;
        }
        if(open<n) find(n,open+1,close,ans+'(');
        if(close<open) find(n,open,close+1,ans+')');

    }
    public List<String> generateParenthesis(int n) {
        list=new ArrayList<>();
        find(n,0,0,"");
        return list;
    }
}