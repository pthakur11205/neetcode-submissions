class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] counts = new int[26];
        for(char c: tasks) {
            counts[c-'A']++;
        }
        Queue<int[]> q = new LinkedList<>();  //cooldown queue
        
        PriorityQueue<Integer> mh = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0; i < 26; i++) {
            if(counts[i]>0) mh.offer(counts[i]);
        }
        int time = 0;
        while(!q.isEmpty() || !mh.isEmpty()) {
            time++;
            if(!mh.isEmpty()) {
                int cnt = mh.poll()-1;
                if(cnt>0) q.offer(new int[]{cnt, time+n});
            }
            // when cooldown is finished, push it back into the heap
            if(!q.isEmpty() && q.peek()[1]==time) mh.offer(q.poll()[0]);
        }
        return time;
    }
}
