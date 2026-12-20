class PrefixTree {
    class TrieNode{
        HashMap<Character , TrieNode>child;
        boolean isEnd ;
        TrieNode(){
            child = new HashMap<>();
            isEnd = false;
        }
    }
    TrieNode root;
    public PrefixTree() {
        root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode curr = root;
        for(char ch : word.toCharArray()){
            if(curr.child.containsKey(ch)){
                curr = curr.child.get(ch);
            }else{
                TrieNode newNode = new TrieNode();
                curr.child.put(ch , newNode);
                curr=newNode;
            }
        }
        curr.isEnd = true;
    }

    public boolean search(String word) {
        TrieNode curr = root;
        for(char ch : word.toCharArray()){
            if(curr.child.containsKey(ch)){
                curr = curr.child.get(ch);
            }else{
                return false;
            }
        }
        return curr.isEnd;
    }

    public boolean startsWith(String prefix) {
        TrieNode curr = root;
        for(char ch : prefix.toCharArray()){
            if(curr.child.containsKey(ch)){
                curr = curr.child.get(ch);
            }else{
                return false;
            }
        }
        return true;
    }
}
