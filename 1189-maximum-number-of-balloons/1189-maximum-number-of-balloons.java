class Solution {
    public int maxNumberOfBalloons(String text) {
        int count[]=new int[26];

        for(char ch:text.toCharArray())
        {
            count[ch-'a']++;
        }
        
        int[] possible = {
        count['b' - 'a'],
        count['a' - 'a'],
        count['l' - 'a'] / 2,
        count['o' - 'a'] / 2,
        count['n' - 'a']
        };

        int ans = Integer.MAX_VALUE;

        for (int x : possible) { 
            ans = Math.min(ans, x);
        }

        return ans;
        
    }
}