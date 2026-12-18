// Last updated: 12/18/2026, 2:54:44 PM
1
2class Solution {
3    public char repeatedCharacter(String s) {
4        char c='\0';
5        for(int i=0;i<s.length();i++){
6            for(int j=0;j<i;j++){
7            if(s.charAt(i)==s.charAt(j)){
8                return s.charAt(i);
9            }
10            }
11        }
12        return c;
13    }
14}