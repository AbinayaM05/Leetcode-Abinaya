// Last updated: 12/18/2026, 2:53:49 PM
1class Solution {
2    public int sumOfUnique(int[] nums) {
3        HashSet<Integer> seen = new HashSet<>();
4        HashSet<Integer> duplicate = new HashSet<>();
5        int r = 0;
6        for(int c : nums) {
7            if(duplicate.contains(c)) continue;
8            if(seen.add(c)) r += c;
9            else {
10                r -= c;
11                duplicate.add(c);
12            }
13        }
14        return r;
15    }
16}