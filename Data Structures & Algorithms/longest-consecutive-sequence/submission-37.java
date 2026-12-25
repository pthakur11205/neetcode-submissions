class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        int res = 0;
        for(int num: nums) seen.add(num);
        for(int n: seen) {
            if(!seen.contains(n-1)) {
                int length = 0;
                while(seen.contains(n+length)) {
                    length++;
                }
                res = Math.max(res, length);
            }
        }
        return res;
    }
}
