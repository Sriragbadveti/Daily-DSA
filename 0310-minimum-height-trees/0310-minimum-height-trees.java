class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        //we can use a brute-force n^2 solution of considering every node as the root but as the cosntraints wouldnt allow us to do that...
        //we can do something like since we are dealing with a tree insert all the nodes in a queue with indegree one instead of inserting nodes with indeg 0 we''ll insert indeg nodes 1 beacsue they tend to be the leaves
        //explore their neighbours until we are left with 2 nodes becasue an even tree will have atmost 2 nodes at their leafs so yea

         if(n == 1) return new ArrayList<>(List.of(0));

        Queue<Integer> queue = new LinkedList<>();
        //process the indegrees
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        //create the graphing
        for (int node[] : edges) {
            int u = node[0];
            int v = node[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int indegree[] = new int[n];

        //now calculate the indegree
        for (int node[] : edges) {
            int u = node[0];
            int v = node[1];

            indegree[u]++;
            indegree[v]++;
        }
        //now insert all the indegree with 1 into the queue
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 1) {
                queue.offer(i);
            }
        }

        int remainingNodes = n;

        //now loop level by level
        while (remainingNodes > 2) {

            int size = queue.size();
            remainingNodes -= size;

            for (int i = 0; i < size; i++) {
                int curr = queue.remove();
                for (int neighbour : adj.get(curr)) {

                    indegree[neighbour]--;

                    if (indegree[neighbour] == 1) {
                        queue.offer(neighbour);
                    }
                }

            }
        }
        return new ArrayList<>(queue);
    }
}