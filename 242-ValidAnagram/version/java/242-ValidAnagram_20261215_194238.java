// Last updated: 12/15/2026, 7:42:38 PM
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        char c1[] = s.toCharArray();
4        char c2[] = t.toCharArray();
5        Arrays.sort(c1);
6        Arrays.sort(c2);
7        return Arrays.equals(c1,c2);
8    }
9}