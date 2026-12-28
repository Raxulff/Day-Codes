class Solution {
    public int titleToNumber(String columnTitle) {
        int num = 0;
        // same as reading a base 26 number: A = 1 ... Z = 26
        for (char c : columnTitle.toCharArray()) {
            num = num * 26 + (c - 'A' + 1);
        }
        return num;
    }
}
