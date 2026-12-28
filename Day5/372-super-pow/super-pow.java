class Solution {
    private static final int MOD = 1337;

    public int superPow(int a, int[] b) {
        int res = 1;
        // reading one more digit d: a^(10*old + d) = (a^old)^10 * a^d
        for (int d : b) {
            res = pow(res, 10) * pow(a, d) % MOD;
        }
        return res;
    }

    private int pow(int base, int exp) {
        base %= MOD;
        int res = 1;
        for (int i = 0; i < exp; i++) res = res * base % MOD;
        return res;
    }
}
