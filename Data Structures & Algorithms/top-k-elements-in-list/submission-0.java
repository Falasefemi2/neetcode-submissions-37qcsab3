class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> counts = new HashMap<>();
        for(int num : nums) {
            counts.put(num, counts.getOrDefault(num, 0) + 1);
        }

        List<Integer>[] buckets = new List[nums.length + 1];

        for(int key : counts.keySet()) {
            int frequency = counts.get(key);
            if(buckets[frequency] == null) {
                buckets[frequency] = new ArrayList<>();
            }
            buckets[frequency].add(key);
        }

        List<Integer> result = new ArrayList<>();
        for(int i = buckets.length - 1; i >= 0 && result.size() < k; i--) {
            if(buckets[i] != null) {
                for(int num : buckets[i]) {
                    result.add(num);
                    if(result.size() == k) {
                        break;
                    }
                }
            }
        }
        return result.stream().mapToInt(i -> i).toArray();
    }
}
