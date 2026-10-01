class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> curr=new ArrayList<>();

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
            curr.add(candidates[i]);
            comSum(candidates,target-candidates[i],i,curr,ans);
            curr.remove(curr.size()-1);
        }
    }
}