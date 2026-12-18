// Last updated: 12/18/2026, 3:11:28 PM
1class Solution {
2    public int isPrefixOfWord(String sentence, String searchWord) {
3        String[] arr = sentence.split(" ");               
4        int n=arr.length;
5        
6        for(int i=0; i<n; i++){
7            if(arr[i].startsWith(searchWord)){                
8                return i+1;
9            }
10        }
11
12        return -1;
13    }
14}