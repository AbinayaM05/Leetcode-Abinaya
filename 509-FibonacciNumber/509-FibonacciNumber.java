// Last updated: 12/7/2026, 2:10:58 PM
1class Solution {
2    public int fib(int n) {
3        int a=0,b=1,c=0;
4        if(n<=1)
5        return n;
6            for(int i=2;i<=n;i++){
7                c=a+b;
8                a=b;
9                b=c;
10            }
11            return c;
12    }    
13}