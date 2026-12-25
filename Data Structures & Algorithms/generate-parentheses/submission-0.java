class Solution {
    List<String> ans = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        backtracking(n, 0, 0, "");
        return ans;
    }

    public void backtracking(int n, int open, int close, String str) {

        if (str.length() == 2 * n) {
            ans.add(str);
            return;
        }

        if (open < n) {
            String s = str + "(";
            backtracking(n, open + 1, close, s);
        }

        if (close < open) {
            String s2 = str + ")";
            backtracking(n, open, close + 1, s2);
        }
    }
}