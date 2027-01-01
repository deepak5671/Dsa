/*
Problem Statement (Disjoint Set Union / Union-Find)
There are n elements numbered 0 to n-1, each in its own set at the start.
Support these operations quickly:
- union(x, y): merge the sets that contain x and y
- find(x): return the representative (root) of the set that contains x
- isConnected(x, y): tell whether x and y are in the same set
- getSize(x): size of the set that contains x
- getComponents(): number of separate sets left

Input: n = 5, union(0,1), union(1,2), union(3,4)
Output: isConnected(0,2) = true, isConnected(0,3) = false, getSize(2) = 3, components = 2
Explanation: {0,1,2} and {3,4} are the two sets left.
*/

import java.util.Arrays;

class DSU {
    private int[] parent;
    private int[] size;
    private int components;

    public DSU(int n) {
        parent = new int[n];
        size = new int[n];
        components = n;

        for (int i = 0; i < n; i++) {
            parent[i] = i; // Each node is initially its own parent
            size[i] = 1;   // Initial size of each component is 1
        }
    }

    // Find the representative (root) of the set with Path Compression
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Merge two sets by Size. Returns true if merged, false if already in the same set
    public boolean union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return false;
        }

        // Attach the smaller tree under the root of the larger tree
        if (size[rootX] < size[rootY]) {
            parent[rootX] = rootY;
            size[rootY] += size[rootX];
        } else {
            parent[rootY] = rootX;
            size[rootX] += size[rootY];
        }

        components--;
        return true;
    }

    // Helper: Check if two elements are in the same set
    public boolean isConnected(int x, int y) {
        return find(x) == find(y);
    }

    // Helper: Get the size of the component containing x
    public int getSize(int x) {
        return size[find(x)];
    }

    // Helper: Get the total number of disjoint sets
    public int getComponents() {
        return components;
    }

    public static void main(String[] args) {
        DSU dsu = new DSU(5);
        dsu.union(0, 1);
        dsu.union(1, 2);
        dsu.union(3, 4);

        System.out.println("isConnected(0, 2): " + dsu.isConnected(0, 2));
        System.out.println("isConnected(0, 3): " + dsu.isConnected(0, 3));
        System.out.println("getSize(2): " + dsu.getSize(2));
        System.out.println("components: " + dsu.getComponents());
        System.out.println("union(0, 2) again: " + dsu.union(0, 2));
        System.out.println("sizes: " + Arrays.toString(new int[] { dsu.getSize(0), dsu.getSize(3) }));
    }
}

/*
 Time Complexity
- O(α(n)) amortized per find / union → Path compression plus union by size keep the trees
  almost flat; α is the inverse Ackermann function, at most 4 for any practical n.
- O(n) to build the DSU.
 Space Complexity
- O(n) → The parent and size arrays hold one entry per element.
*/
