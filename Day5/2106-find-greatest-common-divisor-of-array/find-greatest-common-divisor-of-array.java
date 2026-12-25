class Solution {
    public int findGCD(int[] nums) { int a = nums[0], b = nums[0]; for (int x : nums) { a = Math.min(a, x); b = Math.max(b, x); } while (a > 0) { int t = b % a; b = a; a = t; } return b; }
}