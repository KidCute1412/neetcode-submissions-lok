class Solution {
    public int[][] kClosest(int[][] points, int k) {
        // 12/12, in love and in neetcode flow =)))
        // -------------------------------------------
        // Intuition: So I'm gotta figure out the pattern to use priority queue is the k-th "most" elements.
        // This is just about finding the top k elements where their distances to the origin (0, 0) are among the top k shortest values. 
        // Technically, I need to use max heap, not min heap, because removing the root is removing the largest one. I need to maintain a max heap of size k, when adding a new element, I check if this heap size exceeds k -> remove the root
        // The only problem that I need to know to solve this assignment is that: the condition of order in PriorityQueue<>(condition)
        // condition type: (a, b) -> compare(a,b). when offer(x), x is a. compare(a,b) return < 0 -> order of a and b is wrong so need swapping, >=0 means it's alright
        PriorityQueue<List<Integer>> maxHeap = new PriorityQueue<>((a, b) -> compareDistance(a, b)); 
        int n = points.length; // number of points
        if (k > n) return null; // idk is it garanteed but this is shit and has no answer
        int[][] res = new int[k][2];
        for (int i = 0; i < n; ++i)
        {
            List<Integer> newPoint = new ArrayList<>(Arrays.asList(points[i][0], points[i][1]));
            maxHeap.offer(newPoint);
            if (maxHeap.size() > k) maxHeap.poll();
        }
        for (int i = 0; i < k; ++i)
        {
            List<Integer> root = maxHeap.poll();
            res[i][0] = root.get(0);
            res[i][1] = root.get(1);
        }
        return res;
    }
    private int compareDistance(List<Integer> a, List<Integer> b)
    {
        double distanceA = Math.sqrt(Math.pow(a.get(0), 2) + Math.pow(a.get(1), 2));
        double distanceB = Math.sqrt(Math.pow(b.get(0), 2) + Math.pow(b.get(1), 2));
        if (Math.abs(distanceA - distanceB) < Math.pow(10, -9)) return 0;
        else if(distanceA - distanceB > Math.pow(10, -9)) return -1;
        else return 1;
        
    } 
}
