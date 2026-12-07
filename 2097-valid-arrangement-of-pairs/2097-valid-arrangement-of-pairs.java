class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int m = pairs.length;
        Map<Integer, Deque<Integer>> adj = new HashMap<>(m);
        Map<Integer, Integer> netDegree = new HashMap<>(m);
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            netDegree.put(u, netDegree.getOrDefault(u, 0) + 1);
            netDegree.put(v, netDegree.getOrDefault(v, 0) - 1);
        }
        int startNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : netDegree.entrySet()) {
            if (entry.getValue() == 1) {
                startNode = entry.getKey();
                break;
            }
        }
        int[][] result = new int[m][2];
        int writeIdx = m - 1;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);
        int prevNode = -1;

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = adj.get(curr);

            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pollLast());
            } else {
                stack.pop();
                if (prevNode != -1) {
                    result[writeIdx][0] = curr;
                    result[writeIdx][1] = prevNode;
                    writeIdx--;
                }
                prevNode = curr;
            }
        }
        return result;
    }
}