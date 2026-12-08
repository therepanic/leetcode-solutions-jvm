package minimumOperationsToMakeArrayPalindromic;

import java.util.HashMap;
import java.util.Map;

public class MinimumOperationsToMakeArrayPalindromic {
    public int minOperations(int[] nums) {
        Map<Integer, Integer> code = new HashMap<>();
        int c = 0;
        for (int i = 0; i < nums.length; i++) {
            if (!code.containsKey(nums[i])) {
                code.put(nums[i], c++);
            }
        }
        DSU dsu = new DSU(c);
        int ans = 0;
        for (int i = 0; i < nums.length / 2; i++) {
            if (dsu.find(code.get(nums[i])) != dsu.find(code.get(nums[nums.length -i - 1]))) {
                ans++;
                dsu.union(code.get(nums[i]), code.get(nums[nums.length - i - 1]));
            }
        }
        return ans;
    }

    static class DSU {
        private int[] parent;
        private int[] size;

        public DSU(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        public int find(int i) {
            if (parent[i] == i) {
                return i;
            }
            return parent[i] = find(parent[i]);
        }

        public boolean union(int i, int j) {
            int rootI = find(i);
            int rootJ = find(j);
            if (rootI == rootJ) {
                return false;
            }
            if (size[rootI] < size[rootJ]) {
                parent[rootI] = rootJ;
                size[rootJ] += size[rootI];
            } else {
                parent[rootJ] = rootI;
                size[rootI] += size[rootJ];
            }
            return true;
        }
    }
}
