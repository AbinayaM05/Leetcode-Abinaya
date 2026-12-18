// Last updated: 12/18/2026, 3:20:27 PM
1class Solution {
2    private boolean isPrefixAndSuffix(String str1, String str2) {
3        int n1 = str1.length(), n2 = str2.length();
4        if (n1 > n2) {
5            return false;
6        }
7        return str2.substring(0, n1).equals(str1) && str2.substring(n2 - n1).equals(str1);
8    }
9
10    public int countPrefixSuffixPairs(String[] words) {
11        int n = words.length, count = 0;
12        for (int i = 0; i < n; ++i) {
13            for (int j = i + 1; j < n; ++j) {
14                if (isPrefixAndSuffix(words[i], words[j])) {
15                    count++;
16                }
17            }
18        }
19        return count;
20    }
21}