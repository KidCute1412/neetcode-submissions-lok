class Solution {
    public int[][] kClosest(int[][] points, int k) {
        // 12/12, in love and in neetcode flow =)))
        // -------------------------------------------
        // Intuition: So I'm gotta figure out the pattern to use priority queue is the k-th "most" elements.
        // This is just about finding the top k elements where their distances to the origin (0, 0) are among the top k shortest values. 
        // Technically, I need to use max heap, not min heap, because removing the root is removing the largest one. I need to maintain a max heap of size k, when adding a new element, I check if this heap size exceeds k -> remove the root
        // The only problem that I need to know to solve this assignment is that: the condition of order in PriorityQueue<>(condition)
        // Comparator (a, b) -> compare(a, b):
        // < 0 : a has higher priority -> a comes out first (closer to root)
        // > 0 : b has higher priority -> b comes out first
        // = 0 : equal priority (ONLY when a and b are truly equal)
        // Must return both < 0 and > 0 correctly: offer() swaps on < 0, poll() swaps on > 0.
        // Tip: Integer.compare(a, b) -> smaller first (min heap)
        // Integer.compare(b, a) -> larger first  (max heap)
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
        // just need to remember -1 case, we need to swap after offering. and remember to write all 3 cases > 0, < 0 and = 0
        double distanceA = Math.sqrt(Math.pow(a.get(0), 2) + Math.pow(a.get(1), 2));
        double distanceB = Math.sqrt(Math.pow(b.get(0), 2) + Math.pow(b.get(1), 2));
        if (Math.abs(distanceA - distanceB) < Math.pow(10, -9)) return 0;
        else if(distanceA - distanceB > Math.pow(10, -9)) return -1;
        else return 1;
        
    } 
}
