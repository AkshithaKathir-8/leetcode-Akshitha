// Last updated: 12/12/2026, 12:33:43 AM
1class Solution {
2    public int maxScore(String s) {
3        int ones=0;
4        for(int i=0;i<s.length();i++){
5            char ch = s.charAt(i);
6            if(ch=='1')
7            ones++;
8        }
9        int zero=0;
10        int max=0;
11        for(int i=0;i<s.length()-1;i++){
12            char ch = s.charAt(i);
13            if(ch=='0')
14            zero++;
15            else
16            ones--;
17            max=Math.max(max,zero+ones);
18        }
19        return max;
20    }
21}