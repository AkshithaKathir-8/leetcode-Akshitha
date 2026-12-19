// Last updated: 12/19/2026, 12:54:41 PM
1class Solution {
2    public boolean canConstruct(String ransomNote, String magazine) {
3        if(magazine.length()<ransomNote.length()){
4            return false;
5        };
6        for(int i=0;i<ransomNote.length();i++){
7         char ch = ransomNote.charAt(i);
8         if(!magazine.contains(String.valueOf(ch))){
9            return false;
10         }
11         magazine = magazine.replaceFirst(String.valueOf(ch),"");
12        }
13        return true;
14    }
15}