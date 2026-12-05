class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<int[]> mh = new PriorityQueue<>((a,b)->Integer.compare(a[1], b[1]));
        Map<Integer, Integer> counts = new HashMap<>();
        for(int num: nums) {
            counts.put(num, counts.getOrDefault(num,0)+1);
        }
        for(Map.Entry<Integer, Integer> entry: counts.entrySet()) {
            mh.offer(new int[]{entry.getKey(), entry.getValue()});
            if(mh.size() > k) mh.poll();
        }
        int[] res = new int[k];
        int index = 0;
        while(!mh.isEmpty()) res[index++] = mh.poll()[0];
        return res;
    }
}
