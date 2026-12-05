class Solution {
    public List<String> letterCombinations(String digits) {
        // 5/12, I have just stopped my first job, and in the next week, I'm gonna start my new job.
        // A lot of things have passed through this period of my life, I'm grateful for everything.
        // You know, the first job encourages my soul a lot, it helps me to believe more in my potential, in my way. Before having it, I doubted about everything, I'm scared of not being standout or extraordinary.
        // In a nutshell, I still want to be better and better, become the one that could handle every challenges come to my life. I want to be rich, have a supercar, have a villa and have a happy family. 
        // A chapter closes is just a proof that I am growing day by day, every doors open and close, I need to be familiar with it because that's just life. 
        // I still have a life to experience, to discover, to enjoy. I should make a promise to myself that I will live a life that there is nothing to regret about... 
        // ----------------------------------
        // Intuition: This problem is kinda easy. The core idea is just permutation from a static map.

        List<String> res = new ArrayList<>();
        int n = digits.length();
        Map<Character, String> map = new HashMap<>();
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");
        StringBuilder candidates = new StringBuilder();
        backtracking(res, digits, n, 0, map, candidates);
        return res;
    }
    private void backtracking(List<String> res, String digits, int n, int i, Map<Character, String> map, StringBuilder candidates)
    {
        if (i == n)
        {
            if (candidates.length() != 0)
                res.add(candidates.toString());
            return;
        }

        String curValues = map.get(digits.charAt(i));
        for(int j = 0; j < curValues.length(); ++j)
        {
            candidates.append(curValues.charAt(j));
            backtracking(res, digits, n, i + 1, map, candidates);
            candidates.deleteCharAt(candidates.length() - 1);
        }
    }
}
