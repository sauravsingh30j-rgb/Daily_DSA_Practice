// Last updated: 20/12/2026, 20:40:03
1import java.util.*;
2
3class Solution {
4    public boolean canMakeArithmeticProgression(int[] arr) {
5        Arrays.sort(arr);
6
7        for (int i = 1; i < arr.length - 1; i++) {
8            if (arr[i] - arr[i - 1] != arr[i + 1] - arr[i]) {
9                return false;
10            }
11        }
12
13        return true;
14    }
15}