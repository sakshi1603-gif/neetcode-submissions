class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int stone : stones){
            pq.add(stone);
        }

        while(pq.size() > 1){
            int x = pq.poll();
            int y = pq.poll();

            int smash = x - y;

            if(smash != 0){
                pq.add(smash);
            }
        }

        return pq.isEmpty() ? 0 : pq.poll();
    }
}