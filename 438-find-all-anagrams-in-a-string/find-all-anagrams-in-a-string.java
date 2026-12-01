class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int n=s.length();
        int m=p.length();

        List<Integer> list=new ArrayList<>();

        if(m>n) return list;

        Map<Character,Integer> temp=new HashMap<>();

        for(int i=0;i<m;i++){
            char ch=p.charAt(i);
            temp.put(ch,temp.getOrDefault(ch,0)+1);
        }

        Map<Character,Integer> map=new HashMap<>(temp);

        int i=0,j=0;
        int count=0,req=temp.size();

        while(j<n){
            char ch=s.charAt(j);

            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)-1);
                if(map.get(ch)==0) count++;
            }

            if(j-i+1==m){
                if(count==req) list.add(i);

                char left=s.charAt(i);

                if(map.containsKey(left)){
                    if(map.get(left)==0) count--;
                    map.put(left,map.get(left)+1);
                }

                i++;
            }

            j++;
        }

        return list;
    }
}