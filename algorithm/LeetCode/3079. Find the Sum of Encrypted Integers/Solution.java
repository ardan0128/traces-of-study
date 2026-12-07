class Solution {
    public int sumOfEncryptedInt(int[] nums) {
        int result = 0;

        for(int num : nums){
            result += encrypt(num);
        }

        return result;
    }

    private int encrypt(int num){
        int max = 0;
        int count = 0;
        int result = 0;

        while(num > 0){
            int temp = num % 10;
            max = Math.max(max, temp);
            num /= 10;
            count++;
        }

        while(count > 0){
            result = result * 10 + max;
            count--;
        }

        return result;
    }
}