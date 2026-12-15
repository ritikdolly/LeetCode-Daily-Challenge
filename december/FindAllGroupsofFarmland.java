import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindAllGroupsofFarmland {

    // Approach 1: here we are using DFS to find the groups of farmland and return the coordinates of the top left and bottom right corners of each group
    class Solution {
        static int r2, c2, m, n;

        static int directions[][] = { { 0, 1 }, { 1, 0 }, { -1, 0 }, { 0, -1 } };

        void dfs(int[][] land, int i, int j) {
            land[i][j] = 0;
            r2 = Math.max(r2, i);
            c2 = Math.max(c2, j);

            for (int[] dir : directions) {
                int r = i + dir[0];
                int c = j + dir[1];

                if (r >= 0 && r < m && c >= 0 && c < n && land[r][c] == 1) {
                    dfs(land, r, c);
                }
            }
        }

        public int[][] findFarmland(int[][] land) {
            List<List<Integer>> list = new ArrayList<>();
            m = land.length;
            n = land[0].length;
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (land[i][j] == 1) {
                        int r1 = i;
                        int c1 = j;
                        r2 = -1;
                        c2 = -1;
                        dfs(land, i, j);

                        list.add(Arrays.asList(r1, c1, r2, c2));
                    }
                }
            }
            int arr[][] = new int[list.size()][4];
            int idx = 0;
            for (List<Integer> ls : list) {
                arr[idx][0] = ls.get(0);
                arr[idx][1] = ls.get(1);
                arr[idx][2] = ls.get(2);
                arr[idx][3] = ls.get(3);
                idx++;
            }
            return arr;
        }
    }
}
