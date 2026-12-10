class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int inc = 1;
        int dec = 1;
        int max = 1;

        for(int i = 1; i < nums.length; i++){
            int pre = nums[i - 1];
            int cur = nums[i];

            if(pre < cur){
                inc++;
                dec = 1;
            }else if(pre > cur){
                dec++;
                inc = 1;
            }else{
                inc = 1;
                dec = 1;
            }

            max = Math.max(max, Math.max(inc, dec));
        }

        return max;
    }
}