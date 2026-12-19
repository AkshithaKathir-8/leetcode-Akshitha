// Last updated: 12/19/2026, 3:02:05 PM
1class Solution {
2    public int majorityElement(int[] nums) {
3        HashMap<Integer,Integer>map = new HashMap<>();
4        for(int n:nums){
5            map.put(n,map.getOrDefault(n,0)+1);
6        }
7        int max=0;
8        int maxkey=0;
9        for(int n : map.keySet()){
10            if(map.get(n)>max){
11            max = map.get(n);
12            maxkey=n;
13            }
14        }
15        return maxkey;
16    }
17}