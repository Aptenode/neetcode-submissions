
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        if (nums == null) {
            throw new IllegalArgumentException("The input can't be null");
        }

        Map<Integer, Integer> numbersFrequency = new HashMap<>();

        for(int number: nums) {
            numbersFrequency.put(number, numbersFrequency.getOrDefault(number, 0) + 1);
        }

        List<Integer>[] bucket = new List[nums.length + 1];

        for (Map.Entry<Integer, Integer> element: numbersFrequency.entrySet()) {
            Integer frequency = element.getValue();
            Integer number = element.getKey();
            if (bucket[frequency] == null) {
                bucket[frequency] = new ArrayList();
            }
            bucket[frequency].add(number);
        }

        int cmpt = 0;
        int[] result = new int[k];
        
        for(int i = bucket.length - 1; i >= 0; i--) {
            if (bucket[i] == null) {
                continue;
            }
            for(Integer number: bucket[i]) {
                result[cmpt++] = number;
                if (cmpt == k) {
                    return (result);
                }
            }
        }

        return new int[] {};
    }
}
