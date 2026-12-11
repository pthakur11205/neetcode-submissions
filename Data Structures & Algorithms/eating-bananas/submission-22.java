class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l=1;
        int r = Arrays.stream(piles).max().getAsInt();
        int res = 0;
        while(l<=r) {
            int k = l + (r-l)/2;
            long time = 0;
            for(int p: piles) {
                time += Math.ceil((double)p/k);
            }
            if(time > h) {
                l = k+1;
            } else {
                res = k;
                r = k-1;
            }
        }
        return res;
    }
}
