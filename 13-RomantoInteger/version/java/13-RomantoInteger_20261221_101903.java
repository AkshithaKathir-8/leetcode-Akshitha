// Last updated: 12/21/2026, 10:19:03 AM
1class Solution {
2    public int romanToInt(String s) {
3        int sum = 0;
4        int prev = 0;
5        for (int i = s.length() - 1; i >= 0; i--) {
6            int curr = 0;
7            switch (s.charAt(i)) {
8                case 'I': curr = 1; break;
9                case 'V': curr = 5; break;
10                case 'X': curr = 10; break;
11                case 'L': curr = 50; break;
12                case 'C': curr = 100; break;
13                case 'D': curr = 500; break;
14                case 'M': curr = 1000; break;
15            }
16            if (curr < prev) {
17                sum -= curr;
18            } else {
19                sum += curr;
20            }
21            prev = curr;
22        }
23        return sum;
24    }
25}