// Last updated: 26/12/2026, 20:43:07
1import java.util.Arrays;
2
3class Solution {
4    public int minimumPushes(String word) {
5        int[] freq = new int[26];
6        for (char c : word.toCharArray()) {
7            freq[c - 'a']++;
8        }
9        
10        Arrays.sort(freq);
11        
12        int totalPushes = 0;
13        for (int i = 25; i >= 0; i--) {
14            if (freq[i] == 0) {
15                break;
16            }
17            int pressCost = (25 - i) / 8 + 1;
18            totalPushes += freq[i] * pressCost;
19        }
20        
21        return totalPushes;
22    }
23}