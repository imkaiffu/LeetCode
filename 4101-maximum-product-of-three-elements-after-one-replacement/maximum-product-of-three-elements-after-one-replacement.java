class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        long limit = 100000L;
        
        long c1 = limit * nums[n - 1] * nums[n - 2];
        long c2 = limit * nums[0] * nums[1];
        long c3 = -limit * nums[0] * nums[n - 1];
        
        return Math.max(c1, Math.max(c2, c3));
    }
}