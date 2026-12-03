class Solution {
    public String longestPalindrome(String s) {
        int n=s.length();

        int max=0;
        int idx=0;

        boolean[][] dp=new boolean[n][n];

        for(int i=0;i<n;i++){
            dp[i][i]=true;
            max=1;
            idx=i;
        }

        for(int i=0;i<n-1;i++){
            if(s.charAt(i)==s.charAt(i+1)){
                dp[i][i+1]=true;
                max=2;
                idx=i;
            }
        }

        for(int l=3;l<=n;l++){
            for(int i=0;i<n-l+1;i++){
                int j=i+l-1;
                if(s.charAt(i)==s.charAt(j) && dp[i+1][j-1]){
                    dp[i][j]=true;
                    if((j-i+1)>max){
                        max=j-i+1;
                        idx=i;
                    }
                }
            }
        }
        return s.substring(idx,idx+max);
    }
}