// Last updated: 12/15/2026, 7:50:45 PM
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        if(s.length()!=t.length()){
4            return false;
5        }
6        HashMap <Character,Integer> map1 = new HashMap <>();
7        HashMap <Character,Integer> map2 = new HashMap <>();
8        for(char ch:s.toCharArray()){
9            map1.put(ch,map1.getOrDefault(ch,0)+1);
10        }
11        for(char ch:t.toCharArray()){
12            map2.put(ch,map2.getOrDefault(ch,0)+1);
13        }
14        return map1.equals(map2);
15    }
16}