class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        int[] count = new int[51];
        int result = 0;

        for(int num : nums){
            count[num]++;
        }

        for(int i = 1; i < 51; i++){
            if(count[i] > 1){
                result ^= i;
            }
        }

        return result;
    }
}