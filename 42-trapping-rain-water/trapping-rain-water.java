class Solution {
    public int trap(int[] height) {
        int n = height.length;

      //  if (n == 0) return 0;

        int[] pref = new int[n];
        int[] suff = new int[n];

        pref[0] = height[0];

        for (int i = 1; i < n; i++) {
            pref[i] = Math.max(pref[i - 1], height[i]);
        }

        suff[n - 1] = height[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            suff[i] = Math.max(suff[i + 1], height[i]);
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            int lmax = pref[i];
            int rmax = suff[i];

            ans += Math.max(0, Math.min(lmax, rmax) - height[i]);
        }

        return ans;
    }
}



// Remember this simple rule
// - If the result is positive → water is trapped.
// - If the result is negative → treat it as 0.
// - If the result is zero → no water is trapped.