// Last updated: 12/21/2026, 8:58:42 AM
1public class Solution {
2    public int maxScore(String inputStr) {
3        int totalOnes = 0;
4        int zerosCount = 0;
5        int onesCount = 0;
6        int bestScore = Integer.MIN_VALUE;
7
8        for (char ch : inputStr.toCharArray()) {
9            if (ch == '1') totalOnes++;
10        }
11
12        for (int i = 0; i < inputStr.length() - 1; i++) {
13            if (inputStr.charAt(i) == '0') zerosCount++;
14            else onesCount++;
15
16            int currentScore = zerosCount + (totalOnes - onesCount);
17            bestScore = Math.max(bestScore, currentScore);
18
19        }
20
21        return bestScore;
22    }
23}