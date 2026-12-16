class Solution {
    public int minMirrorPairDistance(int[] nums) {
        int minDistance = Integer.MAX_VALUE;
        Map<Integer, Integer> lastSeenReverse = new HashMap<>();
        boolean found = false;

        for (int j = 0; j < nums.length; j++) {
            int currentVal = nums[j];

            if (lastSeenReverse.containsKey(currentVal)) {
                int i = lastSeenReverse.get(currentVal);
                minDistance = Math.min(minDistance, j - i);
                found = true;
            }

            lastSeenReverse.put(reverse(currentVal), j);
        }

        return found ? minDistance : -1;
    }

    private int reverse(int n) {
        if (n == 0) return 0;
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + (n % 10);
            n /= 10;
        }
        return rev;
    }
}