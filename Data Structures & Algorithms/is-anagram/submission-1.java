class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (char ch : t.toCharArray()) {
            int freq = map.getOrDefault(ch, 0);
            if (freq == 0) {
                return false;
            } else if (freq > 0) {
                map.put(ch, freq - 1);
            }
        }
        for (char ch : map.keySet()) {
            if (map.get(ch) > 0) {
                return false;
            }
        }
        return true;
    }
}
