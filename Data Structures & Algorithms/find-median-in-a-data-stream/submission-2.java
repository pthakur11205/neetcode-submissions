class MedianFinder {

    private Queue<Integer> smalls;
    private Queue<Integer> larges;

    public MedianFinder() {
        smalls = new PriorityQueue<>(Collections.reverseOrder());  // max heap
        larges = new PriorityQueue<>();  // min heap
    }
    
    public void addNum(int num) {
        smalls.offer(num);
        larges.offer(smalls.poll());
        if(larges.size() > smalls.size()) smalls.offer(larges.poll());
    }
    
    public double findMedian() {
        if(smalls.size() > larges.size()) return smalls.peek();
        return ((long)smalls.peek()+larges.peek())/2.0;
    }
}
