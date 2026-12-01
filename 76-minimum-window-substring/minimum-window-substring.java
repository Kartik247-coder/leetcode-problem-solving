class Solution {
    public String minWindow(String s, String t) {
        int n=s.length();
        int m=t.length();

        Map<Character,Integer> map=new HashMap<>();

        for(int i=0;i<m;i++){
            char ch=t.charAt(i);

            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        Map<Character,Integer> temp=new HashMap<>(map);

        int start=-1;

        int i=0,j=0;

        int min=Integer.MAX_VALUE;

        int count=0;

        int req=map.size();

        while(j<n){
            char ch=s.charAt(j);

            if(temp.containsKey(ch)){
                temp.put(ch,temp.get(ch)-1);
                if(temp.get(ch)==0) count++;
            }

            while(count==req){
                if(min>j-i+1){
                    min=j-i+1;
                    start=i;
                }

                char left=s.charAt(i);

                if(temp.containsKey(left)){
                    temp.put(left,temp.get(left)+1);
                    if(temp.get(left)>0) count--;
                }
                i++;
            }
            j++;
        }

        return min==Integer.MAX_VALUE?"":s.substring(start,start+min);

    }
}