class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> counts = new HashMap<>();
        for(int num: nums) {
            counts.put(num, counts.getOrDefault(num, 0)+1); 
        }
        PriorityQueue<int[]> freq = new PriorityQueue<>((a,b) -> Integer.compare(a[0], b[0]));
        for(Map.Entry<Integer, Integer> entry: counts.entrySet()) {
            int count = entry.getValue();
            int num = entry.getKey();
            freq.offer(new int[]{count, num});
            if(freq.size() > k) freq.poll();
        }
        int[] res = new int[k];
        int index = 0;
        while(!freq.isEmpty()) {
            res[index++] = freq.poll()[1];
        }
        return res;
        
    }
}
