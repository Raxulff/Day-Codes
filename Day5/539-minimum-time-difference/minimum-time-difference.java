class Solution {
    public int findMinDifference(List<String> timePoints) {
        int n = timePoints.size();
        int[] mins = new int[n];
        for (int i = 0; i < n; i++) {
            String s = timePoints.get(i);
            mins[i] = Integer.parseInt(s.substring(0, 2)) * 60 + Integer.parseInt(s.substring(3));
        }
        Arrays.sort(mins);
        // last time to first time, going past midnight
        int best = mins[0] + 1440 - mins[n - 1];
        for (int i = 1; i < n; i++) best = Math.min(best, mins[i] - mins[i - 1]);
        return best;
    }
}
