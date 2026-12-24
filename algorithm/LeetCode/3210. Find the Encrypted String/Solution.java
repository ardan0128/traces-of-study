class Solution {
    public String getEncryptedString(String s, int k) {
        int n = s.length();
        k %= n;
        char[] chars = new char[n];

        for(int i = 0; i < n; i++){
            chars[i] = s.charAt((i + k) % n);
        }

        return new String(chars);
    }
}