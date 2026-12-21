// Last updated: 12/21/2026, 11:53:11 AM
1class Solution {
2    public int longestPalindrome(String s) {
3        int arr[] = new int[128];
4        int count = 0;
5        for (int i = 0; i < s.length(); i++) {
6            arr[s.charAt(i)]++;
7        }
8        for (int i = 0; i < 128; i++) {
9            count += (arr[i] / 2) * 2;
10        }
11        if (count < s.length()) {
12            count++;
13        }
14        return count;
15    }
16}