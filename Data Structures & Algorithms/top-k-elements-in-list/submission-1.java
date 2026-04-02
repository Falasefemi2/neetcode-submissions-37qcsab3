class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> numStore = new HashMap<>();
        for(int num : nums) {
            numStore.put(num, numStore.getOrDefault(num, 0) + 1);
        }

        List<Integer>[] bucket = new List[nums.length + 1];
        for(int key : numStore.keySet()) {
            int numApp = numStore.get(key);
            if(bucket[numApp] == null) {
                bucket[numApp] = new ArrayList<>();
            }
            bucket[numApp].add(key);
        }

        List<Integer> result = new ArrayList<>();
        for(int i= bucket.length -1; i >= 0 && result.size() < k; i--) {
            if(bucket[i] != null) {
                for(int n : bucket[i]) {
                    result.add(n);
                    if(result.size() == k) {
                        break;
                    }
                }
            }
        }
                        return result.stream().mapToInt(a -> a).toArray();
    }
}
