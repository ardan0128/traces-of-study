class Solution {
    public int numberOfAlternatingGroups(int[] colors) {
        int groups = 0;
        int n = colors.length;

        for(int i = 1; i < n - 1; i++){
            if(colors[i - 1] != colors[i] && colors[i + 1] != colors[i]){
                groups++;
            }
        }

        if(colors[n - 1] != colors[n - 2] && colors[n - 1] != colors[0]){
            groups++;
        }

        if(colors[0] != colors[1] && colors[0] != colors[n - 1]){
            groups++;
        }

        return groups;
    }
}