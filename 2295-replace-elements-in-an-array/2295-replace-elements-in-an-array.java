
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store number and its index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Apply operations
        for (int[] op : operations) {
            int x = op[0];
            int y = op[1];

            int index = map.get(x);

            nums[index] = y;

            map.put(y, index);
        }

        return nums;
    }
}
