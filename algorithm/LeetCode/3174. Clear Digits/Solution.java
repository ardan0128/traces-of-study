class Solution {
    public String clearDigits(String s) {
        int n = s.length();
        char[] chars = new char[n];
        int idx = 0;

        for(int i = 0; i < n; i++){
            char c = s.charAt(i);

            if(c >= '0' && c <= '9'){
                idx--;
            }else{
                chars[idx++] = c;
            }
        }

        return new String(chars, 0, idx);
    }
}