// Last updated: 12/15/2026, 7:47:59 PM
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        if(s.length()!=t.length()){
4            return false;
5        }
6        HashMap <Character,Integer> map1 = new HashMap <>();
7        HashMap <Character,Integer> map2 = new HashMap <>();
8        for(int i=0;i<s.length();i++){
9            char ch = s.charAt(i);
10            map1.put(ch,map1.getOrDefault(ch,0)+1);
11        }
12        for(int i=0;i<t.length();i++){
13            char ch = t.charAt(i);
14            map2.put(ch,map2.getOrDefault(ch,0)+1);
15        }
16        return map1.equals(map2);
17    }
18}