class Solution {
    public int minBitFlips(int start, int goal) {
        if(start==goal) return 0;
        int c=0;
        int xor=start ^ goal;

        while(xor!=0)
        {
            c+=xor&1;
            xor=xor>>1;
        }
        return c;
        
    }
}