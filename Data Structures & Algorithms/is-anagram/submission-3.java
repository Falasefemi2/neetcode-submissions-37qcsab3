class Solution {
    public boolean isAnagram(String s, String t) {
        char[] firstArray = s.toLowerCase().toCharArray();
        char[] secondArray = t.toLowerCase().toCharArray();

        Arrays.sort(firstArray);
        Arrays.sort(secondArray);

        return Arrays.equals(firstArray, secondArray);
    }
}
