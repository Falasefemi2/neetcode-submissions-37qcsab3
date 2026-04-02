class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> words = new HashMap<>();

        for(String str : strs) {
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String sorted = new String(charArray);

            words.computeIfAbsent(sorted, w -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(words.values());
    }
}
