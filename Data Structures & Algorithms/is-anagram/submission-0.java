class Solution {
    public boolean isAnagram(String s, String t) {
        char[] isArray1 = s.toCharArray();
        char[] isArray2 = t.toCharArray();
        Arrays.sort(isArray1);
        Arrays.sort(isArray2);

        return Arrays.equals(isArray1, isArray2);
    }
}
