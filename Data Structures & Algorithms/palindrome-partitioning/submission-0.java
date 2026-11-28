class Solution {
    public List<List<String>> partition(String s) {
        // 28/11, It's a good day because I realize that I can stop liking her and start moving on.
        // There's a lot of chances in the world and I don't need to waste my time chasing a girl that I know that there is no result between us.
        // Hope my life will be so much glorious so that I can be proud to tell my kids about my stories...
        // Suddenly, I miss my home so much. Such tired to be an adult, I just wanna be like when I'm 17. That time is so memorable, things go on plans and nothing to feel stressed on...
        // --------------------------------------------------
        // Intuition: Look at the example, that gives me an information that substrings can't be reordered. We just simply split the original string into substrings, not sort or change the order of each elements.
        // The CORE idea of this problem is that at each index, we can either partition or continue without partitioning. Partition here means we choose that index is the end of a substring, and not partition means we keep iterating and consider that index could be a part of undergoing substring.
        // IMPORTANT: We only perform partitioning when the current substring form a palindrome, and if it reaches the end index but still not a palindrome, that branch won't be added to the result list.
        List<List<String>> res = new ArrayList<>();
        List<String> candidates = new ArrayList<>();
        backtrack(res, s, s.length(), candidates, 0, 0);
        return res;
    }
    private void backtrack(List<List<String>> res, String s, int n, List<String> candidates, int j, int i)
    {
        // j is the beginning of a substring, i is the current index
        // Stop condition
        if (j == n) // this means the last substring is considered correct palindrome and we did traverse all elements in the substring
        {
            res.add(new ArrayList<String>(candidates));
            return;
        }
        if (i == n) // this means the last substring is still not considered a palindrome and the current set is not a valid set
        {
            return;
        }
        // Choose Partitioning
        if (isPalindrome(s.substring(j, i + 1)))
        {
            candidates.add(s.substring(j, i + 1));
            backtrack(res, s, n, candidates, i + 1, i + 1);
            candidates.remove(candidates.size() - 1);
        }
        // Choose not Partitionning
        backtrack(res, s, n, candidates, j, i + 1);
    }
    private boolean isPalindrome(String s)
    {
        int n = s.length();
        int i = 0, j = n - 1;
        while (i <= j)
        {
            if (s.charAt(i) != s.charAt(j))
            {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
