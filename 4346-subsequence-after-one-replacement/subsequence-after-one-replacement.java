class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }
        
        int[] left = new int[n + 1];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                left[i + 1] = j + 1;
                j++;
            } else {
                left[i + 1] = m + 1;
            }
        }
        
        if (left[n] <= m) {
            return true;
        }
        
        int[] right = new int[n + 1];
        right[n] = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                right[i] = j;
                j--;
            } else {
                right[i] = -1;
            }
        }
        
        for (int i = 0; i < n; i++) {
            if (left[i] < right[i + 1]) {
                return true;
            }
        }
        
        return false;
    }
}