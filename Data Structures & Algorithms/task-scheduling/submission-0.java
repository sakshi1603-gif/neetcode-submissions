
class Solution {
    public int leastInterval(char[] tasks, int n) {

        int[] freq = new int[26];

        // Step 1: Count frequency of each task
        for (char task : tasks) {
            freq[task - 'A']++;
        }

        // Step 2: Find maximum frequency
        int maxFreq = 0;

        for (int count : freq) {
            maxFreq = Math.max(maxFreq, count);
        }

        // Step 3: Count tasks having maximum frequency
        int countMax = 0;

        for (int count : freq) {
            if (count == maxFreq) {
                countMax++;
            }
        }

        // Step 4: Calculate minimum intervals
        int intervals = (maxFreq - 1) * (n + 1) + countMax;

        // Step 5: Return the larger value
        return Math.max(tasks.length, intervals);
    }
}
