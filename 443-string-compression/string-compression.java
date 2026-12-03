class Solution {
    public int compress(char[] chars) {
        int n=chars.length;

        int i=0,k=0;

        while(i<n){
            int j=i;
            while(j<n && chars[i]==chars[j])j++;
            chars[k++]=chars[i];
            int count=j-i;
            if(count>1){
                String str=String.valueOf(count);
                for(char c:str.toCharArray()){
                    chars[k++]=c;
                }
            }
            i=j;
        }
        return k;
    }
}