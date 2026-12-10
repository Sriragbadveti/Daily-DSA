class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        //install all the elements into the map
        int n = nums.length;
        int m = operations.length;
        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }

        //now apply the operations procedure
        for (int i = 0; i < m; i++) {
            int oldValue = operations[i][0];
            int newValue = operations[i][1];
            int replacingIndex = map.get(oldValue);
            nums[replacingIndex] = newValue;
            map.remove(oldValue);
            map.put(newValue, replacingIndex);

        }

        return nums;
    }
}