// Last updated: 12/12/2026, 12:56:21 AM
1class Solution {
2    public long sumAndMultiply(int n) {
3        long rev=0;
4        long sum=0;
5        while(n>0){
6            if(n%10!=0){
7            rev = rev*10+n%10;
8            sum+=n%10;
9            }
10            n/=10;
11        }
12        long rev2=0;
13        while(rev>0){
14            rev2=rev2*10+rev%10;
15            rev/=10;
16        }
17        return rev2*sum;
18    }
19}