import java.util.Arrays;

public class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int m = pairs.length;
        int[] coords = new int[m << 1];
        for (int i = 0; i < m; i++) {
            coords[i << 1] = pairs[i][0];
            coords[(i << 1) | 1] = pairs[i][1];
        }

        Arrays.sort(coords);
        int vCount = 0;
        for (int i = 0; i < coords.length; i++) {
            if (i == 0 || coords[i] != coords[i - 1]) {
                coords[vCount++] = coords[i];
            }
        }

        int[] head = new int[vCount];
        Arrays.fill(head, -1);
        int[] to = new int[m];
        int[] next = new int[m];
        int[] degreeDiff = new int[vCount]; 

        for (int i = 0; i < m; i++) {
            int u = binarySearch(coords, vCount, pairs[i][0]);
            int v = binarySearch(coords, vCount, pairs[i][1]);

            to[i] = v;
            next[i] = head[u];
            head[u] = i;

            degreeDiff[u]++;
            degreeDiff[v]--;
        }

        int startNode = binarySearch(coords, vCount, pairs[0][0]);
        for (int i = 0; i < vCount; i++) {
            if (degreeDiff[i] == 1) {
                startNode = i;
                break;
            }
        }

        int[] stack = new int[m + 1];
        int top = 0;
        stack[top++] = startNode;

        int[][] result = new int[m][2];
        int resIdx = m - 1;

        while (top > 0) {
            int u = stack[top - 1];
            int edge = head[u];

            if (edge != -1) {
                head[u] = next[edge];
                stack[top++] = to[edge];
            } else {
                top--;
                if (top > 0) {
                    int prevU = stack[top - 1];
                    result[resIdx][0] = coords[prevU];
                    result[resIdx][1] = coords[u];
                    resIdx--;
                }
            }
        }

        return result;
    }

    private int binarySearch(int[] arr, int len, int target) {
        int low = 0, high = len - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            int val = arr[mid];
            if (val < target) {
                low = mid + 1;
            } else if (val > target) {
                high = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}