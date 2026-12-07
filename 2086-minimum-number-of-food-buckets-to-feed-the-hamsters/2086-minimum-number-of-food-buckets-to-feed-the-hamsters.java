class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; ) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    i += 3; // Bucket at i + 1 also feeds any hamster at i + 2
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                    i += 1;
                } else {
                    return -1;
                }
            } else {
                i += 1;
            }
        }

        return buckets;
    }
}