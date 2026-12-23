
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        if (nums == null) {
            throw new IllegalArgumentException("The input can't be null");
        }

        Map<Integer, Integer> store = new HashMap();
        for (int number: nums) {
            store.put(number, store.getOrDefault(number, 0) + 1);
        }

        List<Integer>[] bucket = new List[nums.length + 1];
        
        for(Map.Entry<Integer, Integer> elem : store.entrySet()) {
            int number = elem.getKey();
            int frequency = elem.getValue();
            if (bucket[frequency] == null) {
                bucket[frequency] = new ArrayList();
            }
            bucket[frequency].add(number);
        }

        int[] res = new int[k];
        int cmpt = 0;

        for (int i = bucket.length - 1; i >= 0 ; i--) {
            if (bucket[i] != null) {
                for(Integer value: bucket[i]) {
                    res[cmpt++] = value;
                    if (cmpt == k) {
                        return res;
                    }
                }
            }
            
        }
        return res;
    }
}
