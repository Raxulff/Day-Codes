class Solution {
    public boolean canMeasureWater(int x, int y, int target) {
        // we can only make multiples of gcd(x, y), up to x + y
        return target <= x + y && target % gcd(x, y) == 0;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
