class Solution {
    public int[] findPreviousSmallerElem(int[] heights) {
        int[] pse = new int[heights.length];
        Stack<Integer> st = new Stack<>();
        Arrays.fill(pse, -1);
        for (int i = 0; i < heights.length; i++) {
            while (!st.isEmpty() && heights[st.peek()] >= heights[i]) {
                st.pop();
            }
            if (!st.isEmpty()) {
                pse[i] = st.peek();
            }
            st.push(i);
        }
        return pse;
    }
    public int[] findNextSmallerElem(int[] heights) {
        int n = heights.length;
        int[] nse = new int[n];
        Stack<Integer> st = new Stack<>();

        Arrays.fill(nse, n);
        st.push(0);

        for (int i = 1; i < n; i++) {
            while (!st.isEmpty() && heights[i] < heights[st.peek()]) {
                nse[st.pop()] = i;
            }
            st.push(i);
        }

        return nse;
    }
    public int largestRectangleArea(int[] heights) {
        int[] pse = findPreviousSmallerElem(heights);
        int[] nse = findNextSmallerElem(heights);

        int maxarea = Integer.MIN_VALUE;
        for(int i = 0;i<heights.length;i++){
            int width = nse[i]-pse[i]-1;
            int area = width * heights[i];
            maxarea = Math.max(maxarea , area );
        }
        return maxarea;
    }
}
