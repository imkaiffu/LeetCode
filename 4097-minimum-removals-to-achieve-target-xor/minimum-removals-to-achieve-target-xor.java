class Solution {
    public int minRemovals(int[] nums, int target) {
        Map<Integer, Integer> dp = new HashMap<>();
        dp.put(0, 0);

        for (int num : nums) {
            Map<Integer, Integer> next = new HashMap<>(dp);
            for (Map.Entry<Integer, Integer> entry : dp.entrySet()) {
                int newXor = entry.getKey() ^ num;
                int newCount = entry.getValue() + 1;
                if (newCount > next.getOrDefault(newXor, -1)) {
                    next.put(newXor, newCount);
                }
            }
            dp = next;
        }

        if (!dp.containsKey(target)) {
            return -1;
        }

        return nums.length - dp.get(target);
    }
}