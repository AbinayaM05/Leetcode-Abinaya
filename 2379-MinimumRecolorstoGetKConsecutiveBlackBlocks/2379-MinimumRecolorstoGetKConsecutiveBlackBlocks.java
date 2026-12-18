// Last updated: 12/18/2026, 2:49:46 PM
1class Solution {
2    public int minimumRecolors(String a, int k) {
3        int m,w=0;
4        for(int i=0;i<k;i++){
5            if(a.charAt(i)=='W'){
6                w+=1;
7            }
8        }
9        m=w;
10        for(int i=k;i<a.length();i++){
11            if(a.charAt(i)=='W'){
12                w+=1;
13            }
14            if(a.charAt(i-k)=='W'){
15                w-=1;
16            }
17            m=Math.min(m,w);
18        }
19        return m;
20    }
21}