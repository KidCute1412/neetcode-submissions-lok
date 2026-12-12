class KthLargest {
    // 12/12, I move to the new topic about priority queue, which I haven't experienced a lot. However, I'm going to conquer this topic right now
    // MIRACULOUSLY, I'm in open relationship with a little girl and I hope everythings will be fine, this path will be happyyyy... :>
    // Intuition: the problem is to build a data structure that only maintains k largest elements, we don't need to care about smaller elements. 
    // Alright, this is about min heap structure and you know, maybe I'm new to it. No matter, I will know this structure and be familiar with it today kkk
    // The KEY to solve this problem is maintaining a min heap with the size of k. So that, the root element will always be the smallest one among the top k-th largest elements -> Whenever the size of the min heap exceeds k, we remove the root (the smallest one in k+1, so the new root will be the smallest one among k)
    PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    int kth;
    public KthLargest(int k, int[] nums) {
        int n = nums.length;
        kth = k;
        for (int i = 0; i < n; ++i)
        {
            add(nums[i]);
        }
    }
    
    public int add(int val) {
        minHeap.offer(val);
        int n =minHeap.size();
        if (n > kth) minHeap.poll();
        return minHeap.peek();
    }
}
