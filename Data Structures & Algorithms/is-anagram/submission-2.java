class Solution {
    public boolean isAnagram(String s, String t) {
      char[] isArray1 = s.toLowerCase().toCharArray();
      char[] isArray2 = t.toLowerCase().toCharArray();

      Arrays.sort(isArray1);
      Arrays.sort(isArray2);

      return Arrays.equals(isArray1, isArray2);
    }
}
