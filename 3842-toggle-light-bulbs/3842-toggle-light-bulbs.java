class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] batti = new int[101];
        List<Integer> res = new ArrayList<>();

        for(int bulbNo : bulbs) batti[bulbNo] = (batti[bulbNo] == 0) ? 1 : 0;
        for(int i=0 ; i<=100 ; i++) {
            if(batti[i] == 1) res.add(i);
        }

        return res;
    }
}