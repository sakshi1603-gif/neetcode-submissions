
class Solution {
    List<String> ans = new ArrayList<>();

    public List<String> letterCombinations(String digits) {

        if (digits.length() == 0) {
            return ans;
        }

        String[] mapping = {
            "", "", "abc", "def", "ghi",
            "jkl", "mno", "pqrs", "tuv", "wxyz"
        };

        backtrack(0, digits, new StringBuilder(), mapping);

        return ans;
    }

    public void backtrack(int index, String digits,
                          StringBuilder current, String[] mapping) {

        // Base case
        if (index == digits.length()) {
            ans.add(current.toString());
            return;
        }

        // Get letters corresponding to current digit
        int digit = digits.charAt(index) - '0';
        String letters = mapping[digit];

        // Explore every possible letter
        for (int i = 0; i < letters.length(); i++) {

            char ch = letters.charAt(i);

            // Choose
            current.append(ch);

            // Explore
            backtrack(index + 1, digits, current, mapping);

            // Undo (Backtrack)
            current.deleteCharAt(current.length() - 1);
        }
    }
}
