class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> l = new ArrayList<>();
        func(0, nums, list, l);
        return list;
    }
    public static void func(int i, int nums[], List<List<Integer>> list, List<Integer> l)
    {
        if(i == nums.length)
        {
            if(!(list.contains(l)))
                list.add(new ArrayList<>(l));
            return;
        }
        l.add(nums[i]);
        func(i + 1, nums, list, l);
        l.remove(l.size() - 1);
        func(i + 1, nums, list, l);
    }
}