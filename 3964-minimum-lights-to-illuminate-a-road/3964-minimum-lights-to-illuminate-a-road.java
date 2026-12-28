class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Step 1: Mark existing bulb coverage
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Build visibility array
        boolean[] visible = new boolean[n];

        int active = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];
            visible[i] = active > 0;
        }

        // Step 3: Greedy placement
        int count = 0;
        int i = 0;

        while (i < n) {

            if (visible[i]) {
                i++;
            } else {
                count++;

                // Place bulb as far right as possible
                int pos = Math.min(i + 1, n - 1);

                // Mark newly illuminated positions
                for (int j = Math.max(0, pos - 1);
                     j <= Math.min(n - 1, pos + 1); j++) {
                    visible[j] = true;
                }

                i++;
            }
        }

        return count;
    }
}