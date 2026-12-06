class Solution {
    public String getPermutation(int n, int k) {
        ArrayList<String> res = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        int arr[] = new int[n];
        int val = 1;
        for(int i = 0; i < n; i++)
        {
            arr[i] = val;
            val++;
        }
        boolean visited[] = new boolean[n];
        func(0, n, k, arr, res, sb, visited);
        return res.get(k - 1);
    }
    public static void func(int idx, int n, int k, int arr[], ArrayList<String> res, StringBuilder sb, boolean visited[])
    {
        if(res.size() == k)
        {
            return;
        }
        if(idx == n)
        {
            res.add(sb.toString());
            return;
        }
        for(int i = 0; i < n; i++)
        {
            if(!visited[i])
            {
                visited[i] = true;
                sb.append(String.valueOf(arr[i]));
                func(idx + 1, n, k, arr, res, sb, visited);
                sb.deleteCharAt(sb.length() - 1);
                visited[i] = false;
                if(res.size() == k)
                {
                    return;
                }
            }
        }
    }
}