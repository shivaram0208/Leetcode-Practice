class Solution {
    public int findCenter(int[][] edges) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0; i < edges.length; i++)
        {
            for(int j = 0; j < edges[i].length; j++)
            {
                int val = edges[i][j];
                if(list.contains(val))
                    return val;
                else
                    list.add(val);
            }
        }
        return 0;
    }
}