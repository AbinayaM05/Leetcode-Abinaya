// Last updated: 12/18/2026, 2:58:23 PM
1class Solution {
2    public int maxRepeating(String sequence, String word) {
3        
4        int count = 0;
5        String temp = word;
6
7        while(sequence.contains(temp)){
8            count++;
9            temp += word;
10        }
11
12        return count;
13    }
14}