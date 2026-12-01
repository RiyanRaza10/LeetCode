class Solution {
    public int matchPlayersAndTrainers(int[] players, int[] trainers) {
        Arrays.sort(players);
        Arrays.sort(trainers);

        int m = players.length , n = trainers.length;
        int i = 0 , j = 0 , res = 0;

        while(i < m && j < n){
            if(players[i] > trainers[j]) j++; 
            else{
                res++;
                i++;
                j++;
            }
        }

        return res;
    }
}