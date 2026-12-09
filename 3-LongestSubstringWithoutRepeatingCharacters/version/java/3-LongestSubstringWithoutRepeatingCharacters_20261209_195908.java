// Last updated: 12/9/2026, 7:59:08 PM
1class Solution {
2    public int lengthOfLongestSubstring(String s) {
3       int max=0;
4       for(int i=0;i<s.length();i++){
5        String temp="";
6        for(int j=i;j<s.length();j++){
7            char ch = s.charAt(j);
8            if(temp.contains(String.valueOf(ch))){
9                break;
10            }
11            temp+=ch;
12            max=Math.max(temp.length(),max);
13        }
14       } 
15       return max;
16    }
17}