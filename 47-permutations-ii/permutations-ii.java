class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        boolean check[] = new boolean[nums.length];
        func(nums, list, res, check);
        return res;
    }
    public static void func(int arr[], List<Integer> list, List<List<Integer>> res, boolean check[])
    {
        if(list.size() == arr.length)
        {
            if(!(res.contains(list)))
                res.add(new ArrayList<>(list));
            return;
        }
        for(int i = 0; i < arr.length; i++)
        {
            if(!check[i])
            {
                check[i] = true;
                list.add(arr[i]);
                func(arr, list, res, check);
                list.remove(list.size() - 1);
                check[i] = false;
            }
        }
    }
}