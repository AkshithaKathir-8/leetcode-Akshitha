// Last updated: 12/11/2026, 7:50:20 PM
1class Solution {
2    public boolean repeatedSubstringPattern(String s) {
3        String str = s+s;
4        return str.substring(1,str.length()-1).contains(s);
5    }
6}