class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        for(int i=0; i < nums.length; i++) {
            if(i > 0 && nums[i]==nums[i-1]) continue;
            if(nums[i]>0) break;
            int l = i+1;
            int r = nums.length-1;
            while(l<r) {
                int sum = nums[i]+nums[l]+nums[r];
                if(sum<0) {
                    l++;
                } else if(sum>0) {
                    r--;
                } else {
                    res.add(List.of(nums[i], nums[l], nums[r]));
                    while(l<nums.length-1 && nums[l]==nums[l+1]) l++;
                    l++;
                    r--;
                }
            }
        }
        return res;
    }
}
