class MedianFinder {

    ArrayList<Integer> list;

    public MedianFinder() {
        list = new ArrayList<>();
    }

    public void addNum(int num) {
        list.add(num);
        Collections.sort(list);
    }

    public double findMedian() {
        int sp = 0;
        int ep = list.size() - 1;

        while (sp <= ep) {
            if (sp == ep) {
                return (double) list.get(sp);
            } 
            else if (sp + 1 == ep) {
                return (double) (list.get(sp) + list.get(ep)) / 2;
            }

            sp++;
            ep--;
        }

        return 0;
    }
}