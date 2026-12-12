class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;

        long min1 = nums[0];
        long min2 = nums[1];

        long max1 = nums[n - 1];
        long max2 = nums[n - 2];

        long x = 100000;

        // Case 1: Two smallest numbers
        long case1 = min1 * min2 * x;

        // Case 2: Two largest numbers
        long case2 = max1 * max2 * x;

        // Case 3: Smallest and largest numbers
        long case3 = min1 * max1 * (-x);

        return Math.max(case1, Math.max(case2, case3));
    }
}
