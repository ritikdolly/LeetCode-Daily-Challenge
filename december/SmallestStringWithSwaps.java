// Date:02-1112-2026
// problem title: 1202. Smallest String With Swaps
// Problem liink: https://leetcode.com/problems/smallest-string-with-swaps/description/?envType=daily-question&envId=2026-12-02

import java.util.*;

public class SmallestStringWithSwaps {

// Approach: Using Union-Find (Disjoint Set Union) to group indices that can be swapped together. Then, for each group, we can sort the characters and place them in the smallest lexicographical order. This approach has a time complexity of O(n log n) due to sorting and space complexity of O(n).
    class Solution {

        int[] parent;
        int[] rank;

        // Find operation
        public int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        // Union operation
        public void union(int a, int b) {

            int rootA = find(a);
            int rootB = find(b);

            if (rootA == rootB) {
                return;
            }

            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
        }

        public String smallestStringWithSwaps(
                String s, List<List<Integer>> pairs) {

            int n = s.length();

            parent = new int[n];
            rank = new int[n];

            // Initially, every index is its own parent
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }

            // Connect the indices
            for (List<Integer> pair : pairs) {
                union(pair.get(0), pair.get(1));
            }

            // Store characters belonging to each component
            Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

            for (int i = 0; i < n; i++) {

                int root = find(i);

                map.putIfAbsent(root, new PriorityQueue<>());

                map.get(root).offer(s.charAt(i));
            }

            // Construct the smallest string
            StringBuilder result = new StringBuilder();

            for (int i = 0; i < n; i++) {

                int root = find(i);

                char smallest = map.get(root).poll();

                result.append(smallest);
            }

            return result.toString();
        }
    }

}
