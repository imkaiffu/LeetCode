class Solution {
    public long minimumTime(int[] d, int[] r) {
        long d1 = d[0], d2 = d[1];
        long r1 = r[0], r2 = r[1];
        long g = gcd(r1, r2);
        long lcm = (r1 / g) * r2;
        
        long low = d1 + d2;
        long high = (d1 + d2) * 3;
        long ans = high;
        
        while (low <= high) {
            long mid = low + (high - low) / 2;
            long avail1 = mid - mid / r1;
            long avail2 = mid - mid / r2;
            long totalAvail = mid - mid / lcm;
            
            if (avail1 >= d1 && avail2 >= d2 && totalAvail >= d1 + d2) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        
        return ans;
    }
    
    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}