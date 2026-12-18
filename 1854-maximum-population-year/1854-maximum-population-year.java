class Solution {
    class Pair{
        int yr;
        int count;

        Pair(int yr , int count){
            this.yr = yr ;
            this.count = count;
        }
    }
    public int maximumPopulation(int[][] logs) {
        ArrayList<Pair> events = new ArrayList<>();

        for(int[] log : logs){
            events.add(new Pair(log[0],1));
            events.add(new Pair(log[1],-1));
        }
       events.sort((a, b) -> {
            if (a.yr != b.yr) {
                return Integer.compare(a.yr, b.yr);
            }
            return Integer.compare(a.count, b.count);
        });

        int max = 0;
        int totalmax = 0;
        int maxYr = 0;

        for (Pair eve : events) {
            if (eve.count == 1) {
                max++;
            } else {
                max--;
            }

            if (max > totalmax) {
                totalmax = max;
                maxYr = eve.yr;
            }
        }

        return maxYr;
    }
}