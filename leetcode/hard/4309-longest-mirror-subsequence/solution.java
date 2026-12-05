class Solution {
    public int longestMirrorSubsequence(int[] nums) {
        int n = nums.length, OFF = 500, W = 1001, H = 26;
        boolean[][][] A = new boolean[n + 1][H][W];
        boolean[][][] B = new boolean[n + 1][H][W];
        A[0][0][OFF] = true;
        for (int p = 0; p < n; p++) {
            for (int c = 0; c < H; c++) {
                for (int s = 0; s < W; s++) {
                    if (!A[p][c][s]) continue;
                    A[p + 1][c][s] = true;
                    int ns = s + nums[p];
                    if (c + 1 < H && ns >= 0 && ns < W) A[p + 1][c + 1][ns] = true;
                }
            }
        }
        B[n][0][OFF] = true;
        for (int q = n - 1; q >= 0; q--) {
            for (int c = 0; c < H; c++) {
                for (int s = 0; s < W; s++) {
                    if (!B[q + 1][c][s]) continue;
                    B[q][c][s] = true;
                    int ns = s + nums[q];
                    if (c + 1 < H && ns >= 0 && ns < W) B[q][c + 1][ns] = true;
                }
            }
        }
        int ans = 1;
        for (int i = 0; i <= n; i++) {
            ans = Math.max(ans, 2 * best(A[i], B[i]));
            if (i < n) ans = Math.max(ans, 2 * best(A[i], B[i + 1]) + 1);
        }
        return ans;
    }

    private int best(boolean[][] a, boolean[][] b) {
        for (int c = a.length - 1; c >= 0; c--)
            for (int s = 0; s < a[c].length; s++)
                if (a[c][s] && b[c][s]) return c;
        return 0;
    }
}