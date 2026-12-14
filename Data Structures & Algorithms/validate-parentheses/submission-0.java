class Solution {
    public boolean isValid(String s) {

        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            char para = s.charAt(i);

            if (para == '(' || para == '[' || para == '{') {
                st.push(para);
            }

            else if (!st.isEmpty() && para == ')' && st.peek() == '(') {
                st.pop();
            }

            else if (!st.isEmpty() && para == ']' && st.peek() == '[') {
                st.pop();
            }

            else if (!st.isEmpty() && para == '}' && st.peek() == '{') {
                st.pop();
            }

            else {
                return false;
            }
        }

        return st.isEmpty();
    }
}