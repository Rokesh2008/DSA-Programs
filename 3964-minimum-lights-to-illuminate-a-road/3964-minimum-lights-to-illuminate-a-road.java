class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] leftBoundary = new int[n];
        Arrays.fill(leftBoundary, -1);

        int rightBoundary = -1;

        for (int i = 0; i < n; i++) {
            if (lights[i] == 0) continue;

            int left = Math.max(0, i - lights[i]);
            int right = Math.min(n - 1, i + lights[i]);

            int l = i;

            while (l >= left) {
                if (leftBoundary[l] != -1) {
                    l = leftBoundary[l] - 1;
                } else {
                    leftBoundary[l] = left;
                    l--;
                }
            }

            int j = Math.max(rightBoundary + 1, i + 1);

            while (j <= right) {
                leftBoundary[j++] = left;
            }

            rightBoundary = Math.max(rightBoundary, right);
        }

        int res = 0;

        for (int i = 0; i < n;) {
            if (leftBoundary[i] == -1) {
                res++;
                i += 3;
            } else {
                i++;
            }
        }

        return res;
    }
}