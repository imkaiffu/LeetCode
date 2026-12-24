class Solution {
    public int bulbSwitch(int n) {
        int count = 0;
        int odd = 1;
        while (n >= odd) {
            n -= odd;
            odd += 2;
            count++;
        }
        return count;
    }
}