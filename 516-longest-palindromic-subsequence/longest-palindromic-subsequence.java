class Solution {
    public static int lcs(String a,String b,int i,int j,int[][]dp){
       if(i<0 ||j<0) return 0;
       if(dp[i][j]!=-1) return dp[i][j];
        if(a.charAt(i)==b.charAt(j)){
            return dp[i][j]=1+lcs(a,b,i-1,j-1,dp);
        }
        else return dp[i][j]=Math.max(lcs(a,b,i-1,j,dp),lcs(a,b,i,j-1,dp));
    }
    public int longestPalindromeSubseq(String s) {
        int n=s.length();
        String rev=new StringBuilder(s).reverse().toString();
        int[][]dp=new int[n][n];
        for(int i=0;i<n;i++){
           Arrays.fill(dp[i],-1);
        }
        return lcs(s,rev,n-1,n-1,dp);
    }
}