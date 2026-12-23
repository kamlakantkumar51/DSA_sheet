class Solution {
    public boolean wordPattern(String pattern, String s) {
        //base case
        String words[] = s.split(" ");
        if(words.length != pattern.length())return false;
        Map<Character,String> map = new HashMap<>();
        Set<String>used = new HashSet<>();
        for(int i=0;i<words.length;i++){
            char ch = pattern.charAt(i);
            if(map.containsKey(ch)){
                if(!map.get(ch).equals(words[i]))return false;
            }else{
                if(!used.add(words[i]))return false;
                map.put(ch,words[i]);
            }
        }
        return true;
    }
}