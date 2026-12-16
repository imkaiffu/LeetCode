class Solution {
    public int maxBalancedSubarray(int[] nums) {
        Map<String, Integer> map = new HashMap<>();
        int xor = 0;
        int diff = 0;
        int maxLen = 0;
        
        map.put("0,0", -1);
        
        for (int i = 0; i < nums.length; i++) {
            xor ^= nums[i];
            if ((nums[i] & 1) == 1) {
                diff++;
            } else {
                diff--;
            }
            
            String key = xor + "," + diff;
            if (map.containsKey(key)) {
                maxLen = Math.max(maxLen, i - map.get(key));
            } else {
                map.put(key, i);
            }
        }
        
        return maxLen;
    }
}