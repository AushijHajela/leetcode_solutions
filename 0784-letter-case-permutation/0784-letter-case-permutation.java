class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> res=new ArrayList<>();

        recurse(s.toCharArray(),0,res);
        return res;
    }
    private void recurse(char[] str,int idx, List<String> res)
    {
        if(idx==str.length)
        {
            res.add(new String(str));
            return;
        }

        if(Character.isLetter(str[idx]))
        {
        if(Character.isUpperCase(str[idx]))
        {
            str[idx]=Character.toLowerCase(str[idx]);
            recurse(str,idx+1,res);

            str[idx]=Character.toUpperCase(str[idx]);
        }
        else
        {
            str[idx]=Character.toUpperCase(str[idx]);
            recurse(str,idx+1,res);

            str[idx]=Character.toLowerCase(str[idx]);
        }
        }
        recurse(str,idx+1,res);
    }
}