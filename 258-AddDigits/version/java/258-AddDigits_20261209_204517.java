// Last updated: 12/9/2026, 8:45:17 PM
1class Solution {
2    public int addDigits(int num) {
3        if(num==0){
4        return 0;
5        }if(num%9!=0){
6        return num%9;
7        }
8        return 9;
9    }
10}