class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<Set<Integer>> itemGraph = new ArrayList<>(n);
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new HashSet<>());
        }

        List<Set<Integer>> groupGraph = new ArrayList<>(m);
        int[] groupIndegree = new int[m];
        for (int i = 0; i < m; i++) {
            groupGraph.add(new HashSet<>());
        }

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                if (itemGraph.get(prev).add(curr)) {
                    itemIndegree[curr]++;
                }
                if (group[prev] != group[curr]) {
                    if (groupGraph.get(group[prev]).add(group[curr])) {
                        groupIndegree[group[curr]]++;
                    }
                }
            }
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, m);
        if (groupOrder.size() != m) {
            return new int[0];
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        if (itemOrder.size() != n) {
            return new int[0];
        }

        Map<Integer, List<Integer>> groupedItems = new HashMap<>();
        for (int item : itemOrder) {
            groupedItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            List<Integer> items = groupedItems.get(g);
            if (items != null) {
                for (int item : items) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<Set<Integer>> graph, int[] indegree, int totalNodes) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < totalNodes; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}