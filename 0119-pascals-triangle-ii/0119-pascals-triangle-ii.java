class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        row.add(1);
        long current = 1;
        for(int k = 1;k<=rowIndex;k++){
            current = current * (rowIndex-k+1)/k;
            row.add((int)current);
        }
        return row;
    }
}