class Solution {
    public static char[][] ans;
    public static List<List<String>>list;
    public static boolean isValid(int i,int j,int n){
        if(i==0) return true;
        
        for(int t=i-1;t>=0;t--){
           if(ans[t][j]=='Q') return false;
        }
        int r=i-1, c=j-1;
        while(r>=0 && c>=0){
             if(ans[r][c]=='Q') return false;
             r--;
             c--;
        }
         r=i-1;
         c=j+1;
        while(r>=0 && c<n){
            if(ans[r][c]=='Q') return false;
            r--;
            c++;
        }

        return true;
    }
    public static void find(int n,int i){
      if(i>=n){
         List<String> temp=new ArrayList<>();
         for(int t=0;t<n;t++){
            temp.add(new String(ans[t]));
         }
         list.add(temp);
         return;
      }
      for(int t=0;t<n;t++){
        if(isValid(i,t,n)){
            ans[i][t]='Q';
            find(n,i+1);
            ans[i][t]='.';
        }
       
      }
     
      return;
    }
    public List<List<String>> solveNQueens(int n) {
        ans=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                ans[i][j]='.';
            }
        }
        list=new ArrayList<>();
        find(n,0);
        return list;
    }
}