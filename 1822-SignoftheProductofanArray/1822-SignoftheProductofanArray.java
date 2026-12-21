// Last updated: 12/21/2026, 11:34:56 AM
1class Solution {
2    public int arraySign(int[] nums) {
3        int neg = 0;
4        for (int c : nums) {
5            if (c == 0) return 0;
6            if (c < 0) neg++;
7        }
8        return neg % 2 == 0 ? 1 : -1;
9    }
10}