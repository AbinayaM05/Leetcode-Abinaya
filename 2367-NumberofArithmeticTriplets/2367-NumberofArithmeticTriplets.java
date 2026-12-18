// Last updated: 12/18/2026, 2:56:02 PM
1class Solution {
2    public int arithmeticTriplets(int[] nums, int diff) {
3        int counter = 0;
4        for (int i = 0; i < nums.length; i++) {
5            for (int j = i + 1; j < nums.length; j++) {
6                for (int k = j + 1; k < nums.length; k++) {
7                    if (nums[k] - nums[j] == diff && nums[j] - nums[i] == diff) {
8                        counter++;
9                    }
10                }
11            }
12        }
13        return counter;
14    }
15}