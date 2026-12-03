class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }

        List<List<Integer>> itemAdj = new ArrayList<>(n);
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemAdj.add(new ArrayList<>());
        }

        List<List<Integer>> groupAdj = new ArrayList<>(groupId);
        int[] groupIndegree = new int[groupId];
        for (int i = 0; i < groupId; i++) {
            groupAdj.add(new ArrayList<>());
        }
        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemAdj.get(prev).add(curr);
                itemIndegree[curr]++;

                if (group[prev] != group[curr]) {
                    groupAdj.get(group[prev]).add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }
        List<Integer> itemOrder = topoSort(itemAdj, itemIndegree);
        List<Integer> groupOrder = topoSort(groupAdj, groupIndegree);

        if (itemOrder.isEmpty() || groupOrder.isEmpty()) {
            return new int[0];
        }
        List<List<Integer>> groupedItems = new ArrayList<>(groupId);
        for (int i = 0; i < groupId; i++) {
            groupedItems.add(new ArrayList<>());
        }
        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }
        int[] result = new int[n];
        int idx = 0;
        for (int grp : groupOrder) {
            for (int item : groupedItems.get(grp)) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> adj, int[] indegree) {
        int totalNodes = adj.size();
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < totalNodes; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(totalNodes);
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);

            for (int next : adj.get(curr)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order.size() == totalNodes ? order : new ArrayList<>();
    }
}