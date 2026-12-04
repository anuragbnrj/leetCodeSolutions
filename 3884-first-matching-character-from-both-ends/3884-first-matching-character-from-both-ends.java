class Solution {
    public int firstMatchingIndex(String s) {
        int size = s.length();

        for (int i = 0; i < size; i++) {
            if (s.charAt(i) == s.charAt(size - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}