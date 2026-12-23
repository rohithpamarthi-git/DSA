import java.util.HashMap;
import java.util.Map;

class Solution {
    public int maxFrequencyElements(int[] nums) {
        Map<Integer, Integer> m = new HashMap<>();
        int maxCount = 0;

        for (int num : nums) {
            m.put(num, m.getOrDefault(num, 0) + 1);
            if (m.get(num) > maxCount) {
                maxCount = m.get(num);
            }
        }

        int total = 0;
        for (int count : m.values()) {
            if (count == maxCount) {
                total += count;
            }
        }

        return total;
    }
}