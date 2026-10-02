class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> curr=new ArrayList<>();

        Arrays.sort(candidates);

        comSum(candidates,target,0,curr,ans);
        return ans;        
    }
    private void comSum(int[] candidates,int target,int start,List<Integer> curr ,List<List<Integer>> ans)
    {
        if(target==0)
        {
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(target<0) return;

        for(int i=start;i<candidates.length;i++)
        {
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }
            
            curr.add(candidates[i]);
            comSum(candidates,target-candidates[i],i+1,curr,ans);
            curr.remove(curr.size()-1);
        }
    }
}