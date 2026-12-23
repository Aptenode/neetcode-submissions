class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] frequencies = this.getFrequencies(tasks);

        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());

        for(int freq: frequencies) {
            if (freq == 0) {
                continue;
            }
            heap.add(freq);
        }

        Deque<int[]> deque = new ArrayDeque<>();
        int counter = 0;
        while(!heap.isEmpty() || !deque.isEmpty()) {
            counter++;
            if (!heap.isEmpty()) {
                int heapMax = heap.poll() - 1;
                if (heapMax > 0) {
                    deque.addLast(new int[] {heapMax, counter + n + 1});
                }
            }
            if (!deque.isEmpty()) {
                int[] dequeValue = deque.getFirst();
                if(dequeValue[1] == counter + 1) {
                    deque.removeFirst();
                    heap.add(dequeValue[0]);
                }
            }
        }

        return counter;
    }

    private int[] getFrequencies(char[] tasks) {
        int[] frequencies = new int[26];         
        for(char c : tasks) {
            frequencies[c - 'A']++;
        }
        return frequencies;
    }

}
