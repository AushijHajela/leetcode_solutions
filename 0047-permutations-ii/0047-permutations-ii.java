class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();

        allPerms(nums,0,ans);

        return ans;
        
    }
    private void allPerms(int[] nums, int idx, List<List<Integer>> ans)
    {
        if(idx==nums.length)
        {
            List<Integer> curr=new ArrayList<>();
            for(int num:nums)
            {
                curr.add(num);
            }
            ans.add(curr);
        }
        Set<Integer> used=new HashSet<>();

        for(int i=idx;i<nums.length;i++)
        {
            if(used.contains(nums[i]))
            {
                continue;
            }
            used.add(nums[i]);

            swap(nums,i,idx);

            allPerms(nums,idx+1,ans);
            swap(nums,idx,i);
        }
    }
    private void swap(int[] nums, int i, int j){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
}