class Solution {
    public int lastStoneWeight(int[] stones) {
        // 12/12, Am I falling in love...
        // ---------------------------------------
        // Intuition: the issue is that I need to find a way that can always find 2 heaviest stones everytime
        // Think about the way to apply priority queue, technically the heap. 
        // I'm going to build a max heap. Then, I poll the root which is the heaviest stone, I smash that one with the new root which is the heaviest or the second heaviest one. If the result is 0, just poll that root too, if the result is anything else, add that value to the max heap and continue until the size of this heap reaches 1 or 0 
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        int n = stones.length;
        // build max heap
        for (int i = 0; i < n; ++i)
        {
            maxHeap.offer(stones[i]);
        }
        // start smashing
        while (maxHeap.size() > 1)
        {
            int heaviest = maxHeap.poll();
            if (maxHeap.size() == 0) break;
            int second = maxHeap.peek();
            int smashingRes = heaviest - second;
            if (smashingRes == 0) maxHeap.poll();
            else{
                maxHeap.poll();
                maxHeap.offer(smashingRes);
            }
        }
        if (maxHeap.size() == 0) return 0;
        return maxHeap.peek();

    }
}
