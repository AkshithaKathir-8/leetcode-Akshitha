// Last updated: 12/19/2026, 12:34:44 PM
1class Solution {
2    public boolean canConstruct(String ransomNote, String magazine) {
3        int[] freq = new int[26];
4        for(int i = 0; i < magazine.length(); i++) {
5            freq[magazine.charAt(i) - 'a']++;
6        }
7        for(int i = 0; i < ransomNote.length(); i++) {
8            if(freq[ransomNote.charAt(i) - 'a'] == 0){
9                return false;
10            }
11            freq[ransomNote.charAt(i) - 'a']--;
12        }
13        return true;
14    }
15}