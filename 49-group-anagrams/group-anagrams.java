class Solution {
    public static String generate(String s){
        int n=s.length();
        int[] freq=new int[26];
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            freq[ch-'a']++;
        }
        StringBuilder str=new StringBuilder();

        for(int i=0;i<26;i++){
            if(freq[i]>0){
                str.append(String.valueOf((char)(i+'a')).repeat(freq[i]));
            }
        }
        return str.toString();
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map=new HashMap<>();

        for(String str:strs){
            String s=generate(str);
            if(!map.containsKey(s)){
                map.put(s,new ArrayList<>());
            }
            map.get(s).add(str);
        }
        return new ArrayList<>(map.values());
    }
}