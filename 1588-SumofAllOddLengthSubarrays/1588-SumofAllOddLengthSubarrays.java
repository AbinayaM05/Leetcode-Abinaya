// Last updated: 12/21/2026, 9:00:22 AM
1class Solution {
2    public int sumOddLengthSubarrays(int[] arr) {
3        int sum = 0;
4        for (int i = 0; i < arr.length; i++)
5            sum += (arr[i] * ((((i + 1) * (arr.length - i)) + 1) / 2));
6        return sum;
7    }
8}