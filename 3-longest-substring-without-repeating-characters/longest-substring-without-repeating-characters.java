class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        Map<Character,Integer> map=new HashMap<>();
        int i=0,j=0;
        int max=Integer.MIN_VALUE;

        while(i<n && j<n){
            char ch=s.charAt(j);
            map.put(ch,map.getOrDefault(ch,0)+1);

            while(map.get(ch)>1){
                char left=s.charAt(i);
                map.put(left,map.get(left)-1);
                i++;
            }
            max=Math.max(max,j-i+1);
            j++;
        }
        if(max==Integer.MIN_VALUE) return 0;
        else return max;
    }
}