class Solution {
    public int countKConstraintSubstrings(String s, int k) {
        int l = 0;
        int zero = 0;
        int one = 0;
        int count = 0;

        for(int r = 0; r < s.length(); r++){
            if(s.charAt(r) == '1'){
                one++;
            }else{
                zero++;
            }

            while(zero > k && one > k){
                if(s.charAt(l++) == '1'){
                    one--;
                }else{
                    zero--;
                }
            }

            count += r - l + 1;
        }

        return count;
    }
}