// Last updated: 12/9/2026, 8:12:22 PM
1class Solution { //Using Recursion
2    public double helper(double x,long n){
3        if(n==0) return 1.0;
4        if(n==1) return x;
5        if(n%2==0){
6            return helper(x*x,n/2);
7        } 
8        return x*helper(x,n-1);
9    }
10    public double myPow(double x, int n) {
11        long N=n;
12        if(N<0){
13            return 1/helper(x,-N);
14        }
15        return helper(x,N);
16    }
17}