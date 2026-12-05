class Solution {
    public boolean checkEqualPartitions(int[] nums, long target) {
        return dfs(nums, 0, 1L, 1L, target, false, false);
    }

    private boolean dfs(int[] nums, int idx, long p1, long p2, long target, boolean u1, boolean u2) {
        if (p1 > target || p2 > target) {
            return false;
        }
        if (idx == nums.length) {
            return u1 && u2 && p1 == target && p2 == target;
        }
        if (dfs(nums, idx + 1, p1 * nums[idx], p2, target, true, u2)) {
            return true;
        }
        return dfs(nums, idx + 1, p1, p2 * nums[idx], target, u1, true);
    }
}