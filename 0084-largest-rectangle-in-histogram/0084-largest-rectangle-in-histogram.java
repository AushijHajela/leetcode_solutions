class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;

        int left[]=new int[n];
        int right[]=new int[n];

        Arrays.fill(left,0);
        Arrays.fill(right,0);

        Stack<Integer> st=new Stack<>();

        for(int i=n-1;i>=0;i--)
        {
            while(!st.isEmpty() && heights[st.peek()]>heights[i])
            {
                st.pop();
            }
            if(st.isEmpty())
            {
                right[i]=n;
            }
            else
            {
                right[i]=st.peek();
            }
            st.push(i);
        }

        st.clear();

        for(int i=0;i<n;i++)
        {
            while(!st.isEmpty() && heights[st.peek()]>=heights[i])
            {
                st.pop();
            }
            if(st.isEmpty())
            {
                left[i]=-1;
            }
            else
            {
                left[i]=st.peek();
            }
            st.push(i);
        }

        int ans=0;
        for(int i=0;i<n;i++)
        {
            int width=right[i]-left[i]-1;
            int currarea=heights[i]*width;
            ans=Math.max(ans,currarea);
        }
        return ans;

        
    }
}