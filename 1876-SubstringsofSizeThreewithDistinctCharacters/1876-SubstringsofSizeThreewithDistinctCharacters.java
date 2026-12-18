// Last updated: 12/18/2026, 2:50:47 PM
1class Solution {
2    public int countGoodSubstrings(String s) {
3
4        int count = 0;
5
6        for (int i = 0; i <= s.length() - 3; i++) {
7
8            HashSet<Character> set = new HashSet<>();
9
10            set.add(s.charAt(i));
11            set.add(s.charAt(i + 1));
12            set.add(s.charAt(i + 2));
13
14            if (set.size() == 3)
15                count++;
16        }
17
18        return count;
19    }
20}