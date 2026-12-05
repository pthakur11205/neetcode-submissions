class Solution {
    public int characterReplacement(String s, int k) {
        int l=0, maxF=0, length=0;
        Map<Character, Integer> map = new HashMap<>();
        for(int r=0; r < s.length(); r++) {
            map.put(s.charAt(r), map.getOrDefault(s.charAt(r), 0)+1);
            maxF = Math.max(maxF, map.get(s.charAt(r)));
            while(r-l+1-k > maxF) {
                map.put(s.charAt(l), map.get(s.charAt(l))-1);
                l++;
            }
            length = Math.max(length, r-l+1);
        }
        return length;
    }

    // map: {A: 4, B: 1}
    // l=0, maxF = 3, length=4, r=4
}
