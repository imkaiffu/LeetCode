class Solution {
    public int minCost(int[] startPos, int[] homePos, int[] rowCosts, int[] colCosts) {
        int cost = 0;
        int sr = startPos[0];
        int sc = startPos[1];
        int hr = homePos[0];
        int hc = homePos[1];

        if (sr < hr) {
            for (int r = sr + 1; r <= hr; r++) {
                cost += rowCosts[r];
            }
        } else if (sr > hr) {
            for (int r = sr - 1; r >= hr; r--) {
                cost += rowCosts[r];
            }
        }

        if (sc < hc) {
            for (int c = sc + 1; c <= hc; c++) {
                cost += colCosts[c];
            }
        } else if (sc > hc) {
            for (int c = sc - 1; c >= hc; c--) {
                cost += colCosts[c];
            }
        }

        return cost;
    }
}