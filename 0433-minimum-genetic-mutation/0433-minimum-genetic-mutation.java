class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {
        Set<String> valid = new HashSet<>(Arrays.asList(bank));
        if(!valid.contains(endGene))return -1;
        Queue<String > q = new LinkedList<>();
        Set<String > s = new HashSet<>();
        q.add(startGene);
        s.add(startGene);
        char genes[] = {'A','C','G','T'};
        int steps = 0;
        while(!q.isEmpty()){
            for(int size = q.size();size>0;size--){
                String curr = q.poll();
                if(curr.equals(endGene))return steps;
                char arr[] = curr.toCharArray();
                for(int i=0;i<arr.length;i++){
                    char old = arr[i];
                    for(char g:genes){
                        arr[i] = g;
                        String next = new String(arr);
                        if(valid.contains(next) && s.add(next))q.add(next);
                    }
                    arr[i] = old;
                }
            }
            steps++;
        }
        return -1;
    }
}