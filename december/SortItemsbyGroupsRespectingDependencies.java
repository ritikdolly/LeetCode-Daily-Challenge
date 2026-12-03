// Date: 03-12-2026
// problem title: 1203. Sort Items by Groups Respecting Dependencies
// Problem link: https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies

import java.util.*;

class SortItemsbyGroupsRespectingDependencies {

    class Solution {

        public int[] sortItems(int n, int m, int[] group,
                List<List<Integer>> beforeItems) {

            // Assign a unique group to every ungrouped item
            for (int i = 0; i < n; i++) {
                if (group[i] == -1) {
                    group[i] = m++;
                }
            }

            // Create item and group graphs
            List<List<Integer>> itemGraph = new ArrayList<>();
            List<List<Integer>> groupGraph = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                itemGraph.add(new ArrayList<>());
            }

            for (int i = 0; i < m; i++) {
                groupGraph.add(new ArrayList<>());
            }

            int[] itemIndegree = new int[n];
            int[] groupIndegree = new int[m];

            // Build both graphs
            for (int i = 0; i < n; i++) {

                for (int prev : beforeItems.get(i)) {

                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;

                    // Add group dependency only
                    // when groups are different
                    if (group[prev] != group[i]) {

                        groupGraph.get(group[prev])
                                .add(group[i]);

                        groupIndegree[group[i]]++;
                    }
                }
            }

            // Topological sort of groups
            List<Integer> groupOrder = topologicalSort(groupGraph, groupIndegree);

            if (groupOrder.size() != m) {
                return new int[0];
            }

            // Topological sort of items
            List<Integer> itemOrder = topologicalSort(itemGraph, itemIndegree);

            if (itemOrder.size() != n) {
                return new int[0];
            }

            // Store sorted items according to their groups
            Map<Integer, List<Integer>> map = new HashMap<>();

            for (int item : itemOrder) {
                map.computeIfAbsent(
                        group[item],
                        k -> new ArrayList<>()).add(item);
            }

            // Build final answer group by group
            int[] result = new int[n];
            int index = 0;

            for (int g : groupOrder) {

                for (int item : map.getOrDefault(
                        g, new ArrayList<>())) {

                    result[index++] = item;
                }
            }

            return result;
        }

        // Kahn's Algorithm
        private List<Integer> topologicalSort(
                List<List<Integer>> graph,
                int[] indegree) {

            Queue<Integer> queue = new LinkedList<>();
            List<Integer> result = new ArrayList<>();

            for (int i = 0; i < indegree.length; i++) {
                if (indegree[i] == 0) {
                    queue.offer(i);
                }
            }

            while (!queue.isEmpty()) {

                int node = queue.poll();
                result.add(node);

                for (int neighbor : graph.get(node)) {

                    indegree[neighbor]--;

                    if (indegree[neighbor] == 0) {
                        queue.offer(neighbor);
                    }
                }
            }

            return result;
        }
    }

    public static void main(String[] args) {

        SortItemsbyGroupsRespectingDependencies obj =
                new SortItemsbyGroupsRespectingDependencies();

        Solution solution = obj.new Solution();

        int n = 8;
        int m = 2;
        int[] group = {-1, -1, 1, 0, 0, 1, 0, -1};

        List<List<Integer>> beforeItems = new ArrayList<>();

        beforeItems.add(Arrays.asList());
        beforeItems.add(Arrays.asList(6));
        beforeItems.add(Arrays.asList(5));
        beforeItems.add(Arrays.asList(6));
        beforeItems.add(Arrays.asList(3, 6));
        beforeItems.add(Arrays.asList());
        beforeItems.add(Arrays.asList());
        beforeItems.add(Arrays.asList());

        int[] result = solution.sortItems(n, m, group, beforeItems);

        System.out.println(Arrays.toString(result));
    }
}