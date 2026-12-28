class Solution {
    public List<List<Integer>> filterOccupiedIntervals(int[][] occupiedIntervals, int freeStart, int freeEnd) {
        List<List<Integer>> result = new ArrayList<>();
        if (occupiedIntervals == null || occupiedIntervals.length == 0) {
            return result;
        }

        Arrays.sort(occupiedIntervals, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));

        List<int[]> merged = new ArrayList<>();
        int curStart = occupiedIntervals[0][0];
        int curEnd = occupiedIntervals[0][1];

        for (int i = 1; i < occupiedIntervals.length; i++) {
            int start = occupiedIntervals[i][0];
            int end = occupiedIntervals[i][1];
            if (start <= curEnd + 1) {
                curEnd = Math.max(curEnd, end);
            } else {
                merged.add(new int[]{curStart, curEnd});
                curStart = start;
                curEnd = end;
            }
        }
        merged.add(new int[]{curStart, curEnd});

        for (int[] interval : merged) {
            int start = interval[0];
            int end = interval[1];
            if (end < freeStart || start > freeEnd) {
                result.add(Arrays.asList(start, end));
            } else {
                if (start < freeStart) {
                    result.add(Arrays.asList(start, freeStart - 1));
                }
                if (end > freeEnd) {
                    result.add(Arrays.asList(freeEnd + 1, end));
                }
            }
        }

        return result;
    }
}