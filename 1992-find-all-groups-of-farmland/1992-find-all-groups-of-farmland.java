
import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // Found the top-left corner of a group
                if (land[i][j] == 1) {

                    // Find bottom-right row
                    int r = i;
                    while (r < m && land[r][j] == 1) {
                        r++;
                    }

                    // Find bottom-right column
                    int c = j;
                    while (c < n && land[i][c] == 1) {
                        c++;
                    }

                    result.add(new int[]{i, j, r - 1, c - 1});

                    // Mark this group as visited
                    for (int x = i; x < r; x++) {
                        for (int y = j; y < c; y++) {
                            land[x][y] = 0;
                        }
                    }
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
