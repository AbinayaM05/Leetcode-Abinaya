// Last updated: 12/18/2026, 2:50:13 PM
1class Solution {
2    public int divisorSubstrings(int num, int k) {
3        int c=0;
4        String s=String.valueOf (num);
5        for (int i = 0; i<=s.length()- k; i++) {
6            int v=Integer.parseInt(s.substring(i, i + k));
7            if(v!=0 && num%v==0){
8                c+=1;
9            }
10        }
11        return c;
12    }
13}