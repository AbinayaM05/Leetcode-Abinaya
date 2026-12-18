// Last updated: 12/18/2026, 3:00:19 PM
1class Solution {
2    public String gcdOfStrings(String str1, String str2) {
3        if (!(str1 + str2).equals(str2 + str1)) {
4            return "";
5        }
6
7        int lenGCD = gcd(str1.length(), str2.length());
8        return str1.substring(0, lenGCD);        
9    }
10
11    private int gcd(int len1, int len2) {
12        while (len2 != 0) {
13            int temp = len1 % len2;
14            len1 = len2;
15            len2 = temp;
16        }
17        return len1;
18    }
19}