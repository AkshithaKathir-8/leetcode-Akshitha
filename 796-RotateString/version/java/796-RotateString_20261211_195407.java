// Last updated: 12/11/2026, 7:54:07 PM
1class Solution {
2    public boolean rotateString(String s, String goal) {
3        if(s.length()!=goal.length())
4        return false;
5        String str = s+s;
6        return str.contains(goal);
7    }
8}