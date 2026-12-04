class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> l = new ArrayList<>();
        func(0, nums, list, l);
        return list;
    }
    public static void func(int i, int nums[], List<List<Integer>> list, List<Integer> l)
    {
        if(i == nums.length)
        {
            list.add(new ArrayList<>(l));
            return;
        }
        l.add(nums[i]);
        func(i + 1, nums, list, l); // To add element 
        l.remove(l.size() - 1); // To remove element
        func(i + 1, nums, list, l); // remove in used to skip the element and add the next elements
    }
}