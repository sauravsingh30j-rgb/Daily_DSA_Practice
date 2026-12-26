// Last updated: 26/12/2026, 20:41:13
1import java.util.ArrayList;
2import java.util.List;
3
4class Solution {
5    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
6        boolean[] isOn = new boolean[101];
7        
8        for (int bulb : bulbs) {
9            isOn[bulb] = !isOn[bulb];
10        }
11        
12        List<Integer> result = new ArrayList<>();
13        for (int i = 1; i <= 100; i++) {
14            if (isOn[i]) {
15                result.add(i);
16            }
17        }
18        
19        return result;
20    }
21}