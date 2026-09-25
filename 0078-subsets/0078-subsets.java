class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> allsubset=new ArrayList<>();
        List<Integer> ans=new ArrayList<>();

        getAllSubset(nums, ans, 0, allsubset);

        return allsubset;

        
    }
    private void getAllSubset(int[] nums, List<Integer>ans,int i, List<List<Integer>> allsubset)
    {
        if(i==nums.length)
        {
            allsubset.add(new ArrayList<>(ans));
            return;
        }

        ans.add(nums[i]);
        getAllSubset(nums,ans,i+1, allsubset);

        ans.remove(ans.size()-1);
        getAllSubset(nums,ans,i+1, allsubset);
    }
}