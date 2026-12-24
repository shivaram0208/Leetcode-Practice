class Solution {
    public int bulbSwitch(int n) {
        if(n <= 1)
            return n;
        int count = n;
        for(int i = 2; i <= n; i++)
        {
            int r = (int)Math.sqrt(i);
            if(r * r != i)
                count--;
        }
        return count;
    }
}