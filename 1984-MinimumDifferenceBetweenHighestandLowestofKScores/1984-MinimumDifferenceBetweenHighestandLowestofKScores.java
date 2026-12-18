// Last updated: 12/18/2026, 2:49:07 PM
1class Solution {
2    public int minimumDifference(int[] nums, int k) {
3        Arrays.sort(nums);
4        int ans = Integer.MAX_VALUE, j = k - 1;
5        for(int i = 0; i + j < nums.length; i++) {
6            ans = Math.min(ans, nums[i + j] - nums[i]);
7        }
8        return ans;
9    }
10}