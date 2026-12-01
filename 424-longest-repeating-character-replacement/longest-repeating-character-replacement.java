class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();

        int i=0,j=0;

        Map<Character,Integer>map=new HashMap<>();
        
        int freq=0;

        int max=Integer.MIN_VALUE;

        while(j<n){
            char ch=s.charAt(j);
            map.put(ch,map.getOrDefault(ch,0)+1);

            freq=Math.max(freq,map.get(ch));

            while((j-i+1)-freq>k){
               char left=s.charAt(i);
               int count=map.get(left);
               if(count==1) map.remove(left);
               else map.put(left,count-1);
               i++;
            }
            
            max=Math.max(max,j-i+1);

            j++;
        }
        return max;
    }
}