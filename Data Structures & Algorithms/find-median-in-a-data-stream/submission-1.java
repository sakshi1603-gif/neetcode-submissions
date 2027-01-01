class MedianFinder {

    // Max Heap: smaller half
    PriorityQueue<Integer> small;

    // Min Heap: larger half
    PriorityQueue<Integer> large;

    public MedianFinder() {
        small = new PriorityQueue<>(Collections.reverseOrder());
        large = new PriorityQueue<>();
    }

    public void addNum(int num) {

        small.add(num);

        // Move largest of smaller half to larger half
        large.add(small.poll());

        // Balance heaps (small can have one extra element)
        if (large.size() > small.size()) {
            small.add(large.poll());
        }
    }

    public double findMedian() {

        // Even elements: average of both heap tops
        if (small.size() == large.size()) {
            return (double)(small.peek() + large.peek()) / 2;
        }

        // Odd elements: middle element is at small's top
        return (double) small.peek();
    }
}