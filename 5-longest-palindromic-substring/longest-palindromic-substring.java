class Solution {
    public static boolean subs(String s,int i,int j,int[][]dp){
        if(i>=j) return true;
        if(dp[i][j]!=-1) return dp[i][j]==1;
        if(s.charAt(i)==s.charAt(j)){
            boolean ans=subs(s,i+1,j-1,dp);
            dp[i][j]=ans?1:0;
            return ans;
        }
        dp[i][j]=0;
        return false;
    }
    public String longestPalindrome(String s) {
        int n=s.length();

        int start=0;
        int max=0;

        int[][] dp=new int[n][n];

        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }

        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                if(subs(s,i,j,dp)){
                    if(j-i+1>max){
                        start=i;
                        max=j-i+1;
                    }
                }
            }
        }
        return s.substring(start,start+max);
    }
}