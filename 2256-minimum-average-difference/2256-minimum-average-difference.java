
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long total = 0;
        for (int num : nums) {
            total += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];

            long leftAvg = leftSum / (i + 1);

            int rightCount = n - i - 1;
            long rightAvg = 0;

            if (rightCount > 0) {
                rightAvg = (total - leftSum) / rightCount;
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
}
