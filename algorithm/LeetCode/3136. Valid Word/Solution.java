class Solution {
    public boolean isValid(String word) {
        if(word.length() < 3){
            return false;
        }

        int vowel = 0;
        int conso = 0;

        for(char c : word.toCharArray()){
            if(c >= '0' && c <= '9'){
                continue;
            }

            if(c >= 'a' && c <= 'z'){
                if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                    vowel++;
                }else{
                    conso++;
                }
            }else if(c >= 'A' && c <= 'Z'){
                if(c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U'){
                    vowel++;
                }else{
                    conso++;
                }
            }else{
                return false;
            }
        }

        return vowel != 0 && conso != 0;
    }
}