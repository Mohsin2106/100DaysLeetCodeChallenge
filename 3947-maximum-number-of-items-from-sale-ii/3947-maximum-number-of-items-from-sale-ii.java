class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        // Find maximum factor
        int maxFactor = 0;
        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        // Count how many items have each factor
        int[] count = new int[maxFactor + 1];

        for (int[] item : items) {
            count[item[0]]++;
        }

        // Calculate how many different free items
        // each factor can produce
        int[] gain = new int[maxFactor + 1];

        for (int factor = 1; factor <= maxFactor; factor++) {

            for (int multiple = factor;
                 multiple <= maxFactor;
                 multiple += factor) {

                gain[factor] += count[multiple];
            }

            // The item itself cannot be free
            gain[factor]--;
        }

        // Sort by price
        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long answer = 0;

        for (int[] item : items) {

            int factor = item[0];
            int price = item[1];

            // A special purchase gives 2 items.
            // If it costs >= 2 * minPrice,
            // buying two cheapest normal items is better.
            if (price >= 2 * minPrice) {
                break;
            }

            int copies = Math.min(
                    gain[factor],
                    budget / price
            );

            answer += 2L * copies;
            budget -= copies * price;
        }

        // Use remaining money to buy cheapest items normally
        answer += budget / minPrice;

        return (int) answer;
    }
}