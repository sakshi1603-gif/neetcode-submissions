class Solution {

    class TrieNode {
        HashMap<Character, TrieNode> child;
        String word;

        public TrieNode() {
            child = new HashMap<>();
            word = null;
        }
    }

    List<String> ans = new ArrayList<>();

    public List<String> findWords(char[][] board, String[] words) {

        ans = new ArrayList<>();

        TrieNode root = new TrieNode();

        for (String word : words) {
            buildTree(word, root);
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {

                DFS(root, board, i, j);

            }
        }

        return ans;
    }

    public void buildTree(String word, TrieNode root) {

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

        curr.word = word;
    }

    public void DFS(TrieNode node, char[][] board, int r, int c) {

        if (r < 0 || c < 0 ||
            r >= board.length || c >= board[0].length) {
            return;
        }

        char ch = board[r][c];

        if (!node.child.containsKey(ch)) {
            return;
        }

        TrieNode curr = node.child.get(ch);

        if (curr.word != null) {
            ans.add(curr.word);
            curr.word = null;
        }

        board[r][c] = '#';

        DFS(curr, board, r + 1, c);
        DFS(curr, board, r - 1, c);
        DFS(curr, board, r, c + 1);
        DFS(curr, board, r, c - 1);

        board[r][c] = ch;
    }
}
