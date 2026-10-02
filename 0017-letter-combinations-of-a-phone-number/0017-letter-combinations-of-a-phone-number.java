class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans=new ArrayList<>();

        if(digits.length()==0) return ans;

        String[] map = {
            "", "", "abc", "def", "ghi", "jkl",
            "mno", "pqrs", "tuv", "wxyz"
        };
        letterComb(digits,0,"",map,ans);
        return ans;
        
    }
    private void letterComb(String digits, int idx, String curr, String[] map,List<String> ans)
    {
        if(idx==digits.length())
        {
            ans.add(curr);
            return;
        }
        String letter=map[digits.charAt(idx)-'0'];

        for(int i=0;i<letter.length();i++)
        {
            letterComb(digits,idx+1,curr+letter.charAt(i),map,ans);
        }
        
    }
}