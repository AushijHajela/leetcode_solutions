class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s2.length()<s1.length()) return false;

        int[] c1=new int[26];
        int[] c2=new int[26];

        for(char c:s1.toCharArray())
        {
            c1[c-'a']++;
        }

        int k=s1.length();

        for(int i=0;i<k;i++)
        {
            c2[s2.charAt(i)-'a']++;
        }
        if(same(c1,c2)) return true;

        for(int i=k;i<s2.length();i++)
        {
            c2[s2.charAt(i)-'a']++;
            c2[s2.charAt(i-k)-'a']--;

            if(same(c1,c2)) return true;
        }
        return false;
        
    }
    private boolean same(int[] a, int[] b)
    {
        for(int i=0;i<26;i++)
        {
            if(a[i]!=b[i]) return false;
        }
        return true;
    }
}