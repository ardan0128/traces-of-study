class Solution {
    public int addedInteger(int[] nums1, int[] nums2) {
        int min1 = 1001;
        int min2 = 1001;

        for(int num : nums1){
            min1 = Math.min(min1, num);
        }

        for(int num : nums2){
            min2 = Math.min(min2, num);
        }

        return min2 - min1;
    }
}