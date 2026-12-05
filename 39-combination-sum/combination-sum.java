class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        func(0, candidates, res, list, 0, target);
        return res;
    }
    public static void func(int i, int arr[], List<List<Integer>> res, List<Integer> list, int sum, int target)
    {
        if(sum == target)
        {
            res.add(new ArrayList<>(list));
            return;
        }
        else if(sum > target || i == arr.length)
            return;
        list.add(arr[i]);
        sum += arr[i];
        func(i, arr, res, list, sum, target);
        list.remove(list.size() - 1);
        sum -= arr[i];
        func(i + 1, arr, res, list, sum, target);
    }
}