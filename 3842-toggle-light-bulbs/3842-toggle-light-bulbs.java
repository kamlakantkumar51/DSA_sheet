class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> onbulb = new HashSet<>();
        for(int bulb:bulbs){
            if(!onbulb.add(bulb)){
                onbulb.remove(bulb);
            }

        }
        List<Integer> ans = new ArrayList<>(onbulb);
        Collections.sort(ans);
        return ans;
    }
}