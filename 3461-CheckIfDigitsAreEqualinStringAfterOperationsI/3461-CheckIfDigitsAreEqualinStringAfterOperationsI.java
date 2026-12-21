// Last updated: 12/21/2026, 10:15:45 AM
1class Solution {
2    public boolean hasSameDigits(String s) {
3        int iteration = 0; 
4        char[] arr = s.toCharArray();
5        while (arr.length - iteration != 2) {
6            for (int i = 0; i < arr.length - 1 - iteration; i++) {
7                arr[i] = (char)(((arr[i] - '0') + (arr[i + 1] - '0')) % 10 + '0');
8            }
9            iteration++;
10        }
11        return arr[0] == arr[1];
12    }
13}