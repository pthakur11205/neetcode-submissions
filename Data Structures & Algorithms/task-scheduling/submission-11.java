class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] counts = new int[26];
        for(char c: tasks) {
            counts[c-'A']++;
        }
        Queue<int[]> q = new LinkedList<>();
        PriorityQueue<Integer> mh = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0; i < 26; i++) {
            if(counts[i]>0) mh.offer(counts[i]);
        }
        int time = 0;
        while(!q.isEmpty() || !mh.isEmpty()) {
            time++;
            if(mh.isEmpty()) {
                time = q.peek()[1];
            } else {
                int cnt = mh.poll()-1;
                if(cnt>0) q.offer(new int[]{cnt, time+n});
            }
            if(!q.isEmpty() && q.peek()[1]==time) mh.offer(q.poll()[0]);
        }
        return time;
    }
}
