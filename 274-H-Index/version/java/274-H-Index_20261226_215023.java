// Last updated: 26/12/2026, 21:50:23
1class Solution {
2    public int hIndex(int[] c) {
3        int low=0 , high = c.length;
4        while(low < high){
5            int mid = (low+high+1)/2;
6            int cnt=0;
7            for(int i=0 ; i<c.length ; i++) if(c[i] >= mid) cnt++;
8            if(cnt >= mid) low = mid;
9            else high = high=mid-1;
10        }
11        return low;
12    }
13}