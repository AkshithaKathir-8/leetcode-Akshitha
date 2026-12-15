// Last updated: 12/15/2026, 7:32:40 PM
1class Solution {
2    public int maximumPopulation(int[][] logs) {
3        int []arr=new int[101];
4        for(int i=0;i<logs.length;i++){
5            arr[logs[i][0]-1950]++;//birth
6            arr[logs[i][1]-1950]--;//death
7        }
8        int max=0;
9        int count=0;
10        int year=1950;
11        for(int i=0;i<101;i++){
12            count+=arr[i];
13            if(count>max){
14                max=count;
15                year = 1950+i;
16            }
17        }
18        return year;
19    }
20}