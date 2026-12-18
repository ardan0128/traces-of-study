class Solution {
    public int findPermutationDifference(String s, String t) {
        int n = s.length();
        int result = 0;
        int[] temp = new int[26];

        for(int i = 0; i < n; i++){
            temp[s.charAt(i) - 'a'] = i;
        }

        for(int i = 0; i < n; i++){
            result += Math.abs(i - temp[t.charAt(i) - 'a']);
        }

        return result;
    }
}