// Last updated: 20/12/2026, 21:02:48
1
2class Solution {
3    public int pivotInteger(int n) {
4        int sum = n * (n + 1) / 2;
5        int x = (int) Math.sqrt(sum);
6
7        if (x * x == sum) {
8            return x;
9        }
10
11        return -1;
12    }
13}
14