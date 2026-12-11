class Solution {
    public int divisibleGame(int[] nums) {
        int n = nums.length;
        int maxVal = 0;
        for (int x : nums) {
            if (x > maxVal) {
                maxVal = x;
            }
        }
        
        int[] spf = new int[maxVal + 1];
        for (int i = 2; i <= maxVal; i++) {
            if (spf[i] == 0) {
                for (int j = i; j <= maxVal; j += i) {
                    if (spf[j] == 0) {
                        spf[j] = i;
                    }
                }
            }
        }
        
        Map<Integer, List<Integer>> primeIndices = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int temp = nums[i];
            while (temp > 1) {
                int p = spf[temp];
                primeIndices.computeIfAbsent(p, k -> new ArrayList<>()).add(i);
                while (temp % p == 0) {
                    temp /= p;
                }
            }
        }
        
        long[] pref = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pref[i + 1] = pref[i] + nums[i];
        }
        
        long maxDiff = Long.MIN_VALUE;
        int bestK = 2;
        
        for (int i = 0; i < n; i++) {
            if (nums[i] > 1) {
                if (nums[i] > maxDiff) {
                    maxDiff = nums[i];
                    bestK = spf[nums[i]];
                } else if (nums[i] == maxDiff) {
                    bestK = Math.min(bestK, spf[nums[i]]);
                }
            } else {
                if (-1 > maxDiff) {
                    maxDiff = -1;
                    bestK = 2;
                } else if (-1 == maxDiff) {
                    bestK = Math.min(bestK, 2);
                }
            }
        }
        
        for (Map.Entry<Integer, List<Integer>> entry : primeIndices.entrySet()) {
            int p = entry.getKey();
            List<Integer> idxs = entry.getValue();
            
            long bestStart = Long.MIN_VALUE;
            long currentSum = 0;
            
            for (int m = 0; m < idxs.size(); m++) {
                int idx = idxs.get(m);
                long startVal = pref[idx] - currentSum;
                if (startVal > bestStart) {
                    bestStart = startVal;
                }
                currentSum += 2L * nums[idx];
                long scoreDiff = currentSum - pref[idx + 1] + bestStart;
                
                if (scoreDiff > maxDiff) {
                    maxDiff = scoreDiff;
                    bestK = p;
                } else if (scoreDiff == maxDiff) {
                    bestK = Math.min(bestK, p);
                }
            }
        }
        
        long mod = 1000000007L;
        long ans = ((maxDiff % mod) * bestK) % mod;
        if (ans < 0) {
            ans += mod;
        }
        return (int) ans;
    }
}