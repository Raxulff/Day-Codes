class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        // same remainder at two places means the part between is a multiple of k
        Map<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);
        int rem = 0;
        for (int i = 0; i < nums.length; i++) {
            rem = (int) (((long) rem + nums[i]) % k);
            Integer first = firstIndex.get(rem);
            if (first == null) firstIndex.put(rem, i);
            else if (i - first >= 2) return true;
        }
        return false;
    }
}
