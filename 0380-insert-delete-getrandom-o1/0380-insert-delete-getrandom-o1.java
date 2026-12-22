import java.util.*;
class RandomizedSet {
    private final List<Integer> list = new ArrayList<>();
    private final Map<Integer,Integer> map = new HashMap<>();
    private final Random rnd = new Random();
    public RandomizedSet() {
        
    }
    
    public boolean insert(int val) {
        if(map.containsKey(val))return false;
        map.put(val,list.size());
        list.add(val);
        return true;
    }
    
    public boolean remove(int val) {
        if(!map.containsKey(val))return false;
        int idx = map.get(val);
        int last = list.get(list.size()-1);
        list.set(idx,last);
        map.put(last,idx);
        list.remove(list.size()-1);
        map.remove(val);
        return true;

    }
    
    public int getRandom() {
        return list.get(rnd.nextInt(list.size()));
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */