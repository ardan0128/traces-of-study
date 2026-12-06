class Solution {
    public int minOperations(int[] nums, int k) {
        int oper = 0;

        for(int num : nums){
            if(num < k){
                oper++;
            }
        }

        return oper;
    }
}