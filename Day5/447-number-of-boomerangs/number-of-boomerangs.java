class Solution {
    public int numberOfBoomerangs(int[][] points) {
        int total = 0;
        for (int[] p : points) {
            // group the other points by their distance from p
            Map<Integer, Integer> count = new HashMap<>();
            for (int[] q : points) {
                int dx = p[0] - q[0], dy = p[1] - q[1];
                count.merge(dx * dx + dy * dy, 1, Integer::sum);
            }
            // c points at the same distance give c * (c - 1) ordered pairs
            for (int c : count.values()) total += c * (c - 1);
        }
        return total;
    }
}
