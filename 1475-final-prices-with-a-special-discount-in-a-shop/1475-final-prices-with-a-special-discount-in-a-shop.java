class Solution {
    public int[] finalPrices(int[] prices) {
        Stack<Integer> stack=new Stack<>();
        int ans[]=new int[prices.length];

        for(int i=prices.length-1;i>=0;i--)
        {
            while(!stack.isEmpty() && prices[i]<stack.peek())
            {
                stack.pop();
            }
            ans[i]=prices[i];
            if(!stack.isEmpty())
            {
                ans[i]-=stack.peek();
            }
            stack.push(prices[i]);
        }
        return ans;
    }
}