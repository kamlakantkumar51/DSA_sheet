import java.util.*;
class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        Set<String> seen = new HashSet<>();
        Set<String> repeated = new HashSet<>();
        for(int i=0;i<=s.length()-10;i++){
            String ans = s.substring(i,i+10);
            if(!seen.add(ans)){
                repeated.add(ans);
            }
        }
        return new ArrayList<>(repeated);
    }
}