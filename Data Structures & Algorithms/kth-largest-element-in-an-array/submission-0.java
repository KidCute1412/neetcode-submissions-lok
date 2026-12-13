class Solution {
    public int findKthLargest(int[] nums, int k) {
        // 13/12, the day before my birthday, I don't know whether I have time to practice Algorithm tomorrow haha
        // I still want to better myself. I wanna study more, learn more, develop more, build more in engineering skills and in relationship around
        // Just move forward everyday, and that is the only thing that I can control, yeee
        // ---------------------------------------------
        // Intuition:
        // The easy solution is to sort the entire array and bring out the kth largest element. That will be O(nlog(n)) in time. And obviously, we can solve this in O(n) only by using heap structure
        // Because they require the top kth largest element, it means I just need to maintain a heap with k elements. When its size exceeds k, we need to remove the smallest one, so this will be min heap. Done kkk
        int n = nums.length;
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int i = 0; i < n; ++i)
        {
            minHeap.offer(nums[i]);
            if (minHeap.size() > k)
                minHeap.poll();
        }
        return minHeap.peek();
    }
}
