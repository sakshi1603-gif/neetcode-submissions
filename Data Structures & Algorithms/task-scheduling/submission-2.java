
class Solution {
    public int leastInterval(char[] tasks, int n) {

        // Count frequencies
        int[] freq = new int[26];

        for (char task : tasks) {
            freq[task - 'A']++;
        }

        // Max Heap
        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        for (int count : freq) {
            if (count > 0) {
                pq.offer(count);
            }
        }

        // Queue stores {remaining frequency, available time}
        Queue<int[]> cooldown = new LinkedList<>();

        int time = 0;

        while (!pq.isEmpty() || !cooldown.isEmpty()) {

            time++;

            // Execute most frequent available task
            if (!pq.isEmpty()) {

                int remaining = pq.poll() - 1;

                if (remaining > 0) {
                    cooldown.offer(
                        new int[]{remaining, time + n}
                    );
                }
            }

            // Check whether a task's cooldown is finished
            if (!cooldown.isEmpty() &&
                cooldown.peek()[1] == time) {

                pq.offer(cooldown.poll()[0]);
            }
        }

        return time;
    }
}