class Solution {
    List<List<Integer>> res = new ArrayList<>();
    List<Integer> subset = new ArrayList<>();
    boolean[] pick;
    public List<List<Integer>> permute(int[] nums) {
        pick = new boolean[nums.length];
        dfs(nums, 0);
        return res;
    }

    private void dfs(int[] nums, int i) {
        if(i >= nums.length) {
            res.add(new ArrayList<>(subset));
            return;
        }
        for(int j=0; j < nums.length; j++) {
            if(!pick[j]) {
                subset.add(nums[j]);
                pick[j] = true;
                dfs(nums, i+1);
                pick[j] = false;
                subset.remove(subset.size()-1);
            }
        }

        /*
        {1, 2, 3}
        {1, }       
        */
    }
}
