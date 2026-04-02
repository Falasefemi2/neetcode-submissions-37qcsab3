class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> numStore = new HashSet<>();
        for(int num : nums) {
            if(numStore.contains(num)) {
                return true;
            }
            numStore.add(num);
        }
        return false;
    }
}