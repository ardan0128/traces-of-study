class Solution {
    public double minimumAverage(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;
        double min = 100;

        for(int i = 0; i < n / 2; i++){
            double num = (nums[i] + nums[n - i - 1]) / 2.0;
            min = Math.min(min, num);
        }

        return min;
    }
}