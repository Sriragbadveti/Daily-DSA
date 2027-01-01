class Solution {

    int[] parent;
    int[] size;

    public int find(int node) {
        if(parent[node] == node) {
            return node;
        }

        parent[node] = find(parent[node]);
        return parent[node];
    }

    public void union(int a, int b) {

        int rootA = find(a);
        int rootB = find(b);

        if(rootA == rootB) return;

        if(size[rootA] < size[rootB]) {
            parent[rootA] = rootB;
            size[rootB] += size[rootA];
        }
        else {
            parent[rootB] = rootA;
            size[rootA] += size[rootB];
        }
    }

    public int[] findRedundantConnection(int[][] edges) {

        int n = edges.length;

        parent = new int[n + 1];
        size = new int[n + 1];

        for(int i = 1; i <= n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for(int[] edge : edges) {

            int a = edge[0];
            int b = edge[1];

            if(find(a) == find(b)) {
                return edge;
            }

            union(a, b);
        }

        return new int[0];
    }
}