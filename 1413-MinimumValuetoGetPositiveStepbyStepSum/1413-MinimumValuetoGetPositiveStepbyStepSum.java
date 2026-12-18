// Last updated: 12/18/2026, 3:58:00 PM
1class Solution {
2    public int minStartValue(int[] nums) {
3        int mn = nums[0], n = nums.length;
4        for (int i = 1; i < n; i++) {
5            nums[i] += nums[i - 1];
6            mn = Math.min(mn, nums[i]);
7        }
8        if (mn >= 0) return 1;
9        return -mn + 1;
10    }
11}