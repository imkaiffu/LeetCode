class Solution {
    public int maxTwoEvents(int[][] events) {
        Arrays.sort(events, Comparator.comparingInt(a -> a[0]));
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        int maxPrev = 0;
        int ans = 0;

        for (int[] event : events) {
            int start = event[0];
            int value = event[2];

            while (!pq.isEmpty() && pq.peek()[1] < start) {
                maxPrev = Math.max(maxPrev, pq.poll()[2]);
            }

            ans = Math.max(ans, maxPrev + value);
            pq.offer(event);
        }

        return ans;
    }
}