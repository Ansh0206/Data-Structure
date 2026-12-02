class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        int[] parent = new int[n];
        int[] size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // Connect indices using DSU
        for (List<Integer> pair : pairs) {
            int u = pair.get(0);
            int v = pair.get(1);

            union(u, v, parent, size);
        }

        // Group characters by their connected components
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i, parent);

            map.putIfAbsent(root, new PriorityQueue<>());
            map.get(root).offer(s.charAt(i));
        }

        // Construct lexicographically smallest string
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i, parent);
            ans.append(map.get(root).poll());
        }

        return ans.toString();
    }

    private int find(int x, int[] parent) {
        if (parent[x] != x) {
            parent[x] = find(parent[x], parent);
        }
        return parent[x];
    }

    private void union(int u, int v, int[] parent, int[] size) {
        int rootU = find(u, parent);
        int rootV = find(v, parent);

        if (rootU == rootV) return;

        if (size[rootU] < size[rootV]) {
            parent[rootU] = rootV;
            size[rootV] += size[rootU];
        } else {
            parent[rootV] = rootU;
            size[rootU] += size[rootV];
        }
    }
}
