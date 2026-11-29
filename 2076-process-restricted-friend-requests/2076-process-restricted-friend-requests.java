class Solution {
    private int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        int m = requests.length;
        boolean[] ans = new boolean[m];

        for (int i = 0; i < m; i++) {
            int rootU = find(requests[i][0]);
            int rootV = find(requests[i][1]);

            if (rootU == rootV) {
                // Already in the same friend group
                ans[i] = true;
            } else {
                boolean canBeFriends = true;
                for (int[] res : restrictions) {
                    int rootX = find(res[0]);
                    int rootY = find(res[1]);

                    // Check if merging rootU and rootV connects restricted roots
                    if ((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)) {
                        canBeFriends = false;
                        break;
                    }
                }

                if (canBeFriends) {
                    parent[rootU] = rootV; // Union the two groups
                    ans[i] = true;
                }
            }
        }

        return ans;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Path compression
        }
        return parent[x];
    }
}
