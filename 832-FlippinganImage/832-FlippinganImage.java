// Last updated: 12/18/2026, 1:29:26 PM
1class Solution 
2{
3    public static void flip(int[] arr) 
4    {
5        int i = 0;
6        int j = arr.length - 1;
7        while (i < j) 
8        {
9            int temp = arr[i];
10            arr[i] = arr[j];
11            arr[j] = temp;
12            i++;
13            j--;
14        }
15    }
16    public int[][] flipAndInvertImage(int[][] image) 
17    {
18        int n = image.length;
19        for(int i=0;i<n;i++)
20        {   
21            flip(image[i]); // Flip
22            for(int j=0;j<n;j++)
23                image[i][j] = (image[i][j] == 1) ? 0 : 1; 
24                        }   
25        return image;
26    }
27}