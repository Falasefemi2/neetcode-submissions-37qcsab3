class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numsStore = new HashMap<>();
        for(int i=0; i < nums.length; i++) {
            int compliment = target - nums[i];

            if(numsStore.containsKey(compliment)) {
                return new int[] {numsStore.get(compliment), i};
            }
            numsStore.put(nums[i], i);
        }
        return new int[] {};
    }
}
