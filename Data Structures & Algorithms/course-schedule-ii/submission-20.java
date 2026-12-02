class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] indegree = new int[numCourses];
        Map<Integer, List<Integer>> map = new HashMap<>();
        for(int i=0; i < numCourses; i++) {
            map.put(i, new ArrayList<>());
        }
        for(int[] pre: prerequisites) {
            indegree[pre[0]]++;
            map.get(pre[1]).add(pre[0]);
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i < indegree.length; i++) {
            if(indegree[i]==0) q.offer(i);
        }
        int finish = 0;
        int[] res = new int[numCourses];
        while(!q.isEmpty()) {
            int cur = q.poll();
            res[finish++] = cur;
            for(int nei: map.get(cur)) {
                indegree[nei]--;
                if(indegree[nei]==0) q.offer(nei);
            }
        }

        return (finish==numCourses) ? res: new int[0];
        
    }
}
