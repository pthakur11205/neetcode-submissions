class Solution {
    List<List<Integer>> res = new ArrayList<>();
    List<Integer> subset = new ArrayList<>();
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        dfs(candidates, target, 0);
        return res;
    }

    void dfs(int[] nums, int target, int i) {
        if(target==0) {
            res.add(new ArrayList<>(subset));
            return;
        }
        if(target < 0 || i >= nums.length) return;

        // Choose
        subset.add(nums[i]);
        dfs(nums, target-nums[i], i+1);
        
        // Unchoose
        subset.remove(subset.size()-1);
        while(i < nums.length-1 && nums[i] == nums[i+1]) i++;
        dfs(nums, target, i+1);
    }
}
