class Solution {
    public boolean validPalindrome(String s) {
        int n=s.length();
        
        int i=0,j=n-1;

        while(i<j){
            char ch1=s.charAt(i);
            char ch2=s.charAt(j);

            if(ch1==ch2){
                i++;
                j--;
            }

            else{
                return check(s,i+1,j) || check(s,i,j-1);
            }

        }
        return true;
    }
    public static boolean check(String s,int i,int j){
        while(i<j){
            char ch1=s.charAt(i);
            char ch2=s.charAt(j);

            if(ch1==ch2){
                i++;
                j--;
            }
            else return false;
        }
        return true;
    }
}