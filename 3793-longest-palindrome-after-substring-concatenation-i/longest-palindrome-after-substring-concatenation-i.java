class Solution {
    public int longestPalindrome(String s, String t) {
        int m = s.length();
        int n = t.length();
        int maxLen = 0;

        for (int i = 0; i <= m; i++) {
            for (int j = i; j <= m; j++) {
                for (int k = 0; k <= n; k++) {
                    for (int l = k; l <= n; l++) {
                        int len = (j - i) + (l - k);
                        if (len > maxLen && isPalindrome(s, i, j, t, k, l)) {
                            maxLen = len;
                        }
                    }
                }
            }
        }

        return maxLen;
    }

    private boolean isPalindrome(String s, int i, int j, String t, int k, int l) {
        int lenS = j - i;
        int totalLen = lenS + (l - k);
        int left = 0;
        int right = totalLen - 1;

        while (left < right) {
            char cLeft = left < lenS ? s.charAt(i + left) : t.charAt(k + (left - lenS));
            char cRight = right < lenS ? s.charAt(i + right) : t.charAt(k + (right - lenS));
            if (cLeft != cRight) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}