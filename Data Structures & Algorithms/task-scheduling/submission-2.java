class Solution {
    public int leastInterval(char[] tasks, int n) {
        // 13/12 (Crazily, I've paused this task till today - 27/12 kkk), alright the second medium problem today kk
        // It's a good sign that I'm getting familiar with heap pattern and feel alright to make use of it
        // Have a nice day growing...
        // -----------------------------------------
        // Intuition:
        // So i guess we need to maintain a heap has the size of n + 1, and in that heap, we can't add new element which is the same as the root, when we fully fill the heap, we poll the roll and traverse the array again to perform adding. But, I guess this approach requires O(n^2) in time. 
        // We really need to care about duplicate, because that is the only bottleneck to solve this problem. 
        // Oke, so this problem is a little bit different because it's out of the pattern "k-th" to use heap, heap is here just to retrieve the largest element in O(1). 
        // Approach:
        // I'm gonna use a hashmap to count the frequency of each element, then use max heap to retrieve the largest one because it need executing first. To ensure we don't process that task in cooldown time, a queue shows its value here
        // CRITICAL: I've just figured out that if I only use queue to cool down cycle, I will need to add null or 0 to it, and I can't check whether the queue still contains valuable values or are full of null or 0. That's wrong approach. I need a seperate integer to manage cool down time, and queue is just used for remaining valuable ones
        // Actually, when the cooldown time is over, I must add all value in queue to the heap, not only the top. Because if I just add the top one, remaining elements won't be cooldown successfully, there is only one cooldown that counts exactly the cooldown time for the first element
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        int len = tasks.length;
        int cooldown = n + 1;
        Map<Character, Integer> map = new HashMap<>();
        // Frequency by hashmap 
        for (int i = 0; i < len; ++i)
        {
            map.put(tasks[i], map.getOrDefault(tasks[i], 0) + 1);
        }
        // build max heap
        map.forEach((key, value) -> {
            maxHeap.offer(value);
        });
        // initialize queue 
        Queue<Integer> queue = new ArrayDeque<>();
        int res = 0;
        while (true)
        {
            if (maxHeap.size() != 0)
            {
                int root = maxHeap.poll();
                root--;
                if (root!= 0) queue.offer(root);
            }
            if (!queue.isEmpty()) cooldown--;
            res++;
            if (queue.isEmpty() && maxHeap.isEmpty()) break;
            if (cooldown == 0){ // queue is not empty here
                cooldown = n + 1; // reset cooldown
                while (!queue.isEmpty()){ // SUPER CRITICAL: must add all elements from queue to heap, because time cool down is just used correctly for the first element entering the queue 
                    int newOne = queue.poll(); // re-add value
                    maxHeap.offer(newOne);
                }
            }
        }
        return res;

    }
}
