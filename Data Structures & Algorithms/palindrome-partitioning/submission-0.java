
class Solution {
    List<List<String>> ans = new ArrayList<>();

    public List<List<String>> partition(String s) {
        List<String> temp = new ArrayList<>();
        subStrings(0, s, temp);
        return ans;
    }

    public void subStrings(int idx, String s, List<String> temp) {

        // Base case
        if (idx == s.length()) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        // Explore all possible substrings
        for (int i = idx; i < s.length(); i++) {

            String sub = s.substring(idx, i + 1);

            if (isPalindrome(sub)) {

                // Choose
                temp.add(sub);

                // Explore
                subStrings(i + 1, s, temp);

                // Backtrack
                temp.remove(temp.size() - 1);
            }
        }
    }

    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
