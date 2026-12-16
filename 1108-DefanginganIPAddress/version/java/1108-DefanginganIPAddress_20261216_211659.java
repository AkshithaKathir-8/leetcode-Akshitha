// Last updated: 12/16/2026, 9:16:59 PM
1class Solution {
2    public String defangIPaddr(String address) {
3        String res = "";
4        for(int i=0;i<address.length();i++){
5            char ch = address.charAt(i);
6            if(ch=='.')
7            res+="[.]";
8            else
9            res+=ch;
10        }
11        return res;
12    }
13}