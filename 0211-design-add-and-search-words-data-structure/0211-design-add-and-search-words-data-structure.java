class WordDictionary {
    private final WordDictionary next[] = new WordDictionary[26];
    private boolean isEnd; 
    public WordDictionary() {
        
    }
    
    public void addWord(String word) {
        WordDictionary node = this;
        for (char c : word.toCharArray()) {
            if (node.next[c - 'a'] == null) node.next[c - 'a'] = new WordDictionary();
            node = node.next[c - 'a'];
        }
        node.isEnd = true;
    }
    
    public boolean search(String word) {
        return search(word, 0, this);
    }
    private boolean search(String w, int i, WordDictionary node) {
        if (i == w.length()) return node.isEnd;
        char c = w.charAt(i);
        if (c == '.') {
            for (WordDictionary child : node.next)
                if (child != null && search(w, i + 1, child)) return true;
            return false;
        }
        WordDictionary child = node.next[c - 'a'];
        return child != null && search(w, i + 1, child);
    }
}
/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */