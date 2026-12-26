class Solution {
    public int winningPlayerCount(int n, int[][] pick) {
        int count = 0;

        for(int i = 0; i < n; i++){
            int [] colors = new int[11];

            for(int[] p : pick){
                if(i == p[0]){
                    if(++colors[p[1]] > i){
                        count++;
                        break;
                    }
                }
            }
        }

        return count;
    }
}