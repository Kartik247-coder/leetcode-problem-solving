class Solution {
    public boolean buddyStrings(String s, String goal) {
        int n=s.length();
        int m=goal.length();

        if(m!=n) return false;

        char[] arr1=s.toCharArray();
        char[] arr2=goal.toCharArray();

        int i=0,j=n-1;
        
        while(i<n && arr1[i]==arr2[i]){
            i++;
        }

        while(j>=0 && arr1[j]==arr2[j]){
            j--;
        }

        if(i>j){
            int [] freq=new int[26];

            for(int t=0;t<n;t++){
                char ch=s.charAt(t);
                freq[ch-'a']++;
                if(freq[ch-'a']>1) return true;
            }
            return false;
        }

        char temp=arr1[i];
        arr1[i]=arr1[j];
        arr1[j]=temp;

        String str1=new String(arr1);
        String str2=new String(arr2);

        return str1.equals(str2);

    }
}