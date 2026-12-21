// Last updated: 12/21/2026, 9:39:07 AM
1class Solution {
2    public String removeOuterParentheses(String s) {
3        StringBuilder res=new StringBuilder();
4        int b=0;
5        for(char i:s.toCharArray()){
6            if(i=='('){
7                if(b>0){
8                    res.append(i);
9                }
10                b++;
11            }
12            else{
13                b--;
14                if(b>0){
15                    res.append(i);
16                }
17            }
18        }
19        return res.toString();
20    }
21}