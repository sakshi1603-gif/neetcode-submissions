class WordDictionary {
    class TrieNode {
        HashMap<Character, TrieNode> child;
        boolean isEnd;
        public TrieNode() {
            child = new HashMap<>();
            isEnd = false;
        }
    }
    TrieNode root;
    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode curr = root;
        for (char ch : word.toCharArray()) {
            if (curr.child.containsKey(ch)) {
                curr = curr.child.get(ch);
            } else {
                TrieNode newNode = new TrieNode();
                curr.child.put(ch, newNode);
                curr = newNode;
            }
        }
        curr.isEnd = true;
    }

    public boolean search(String word) {
        return DFS(root, word, 0);
    }
    public boolean DFS(TrieNode curr, String word, int index) {
        if (index == word.length()) {
            return curr.isEnd;
        }
        char ch = word.charAt(index);
        if (ch == '.') {
            for (char key : curr.child.keySet()) {
                if (DFS(curr.child.get(key), word, index + 1)) {
                    return true;
                }
            }
            return false;
        }
        if (!curr.child.containsKey(ch)) {
            return false;
        }
        return DFS(curr.child.get(ch), word, index + 1);
    }
}
