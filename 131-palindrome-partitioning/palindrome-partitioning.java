class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        List<String> list = new ArrayList<>();
        func(0, s, res, list);
        return res;

    }
    
    public static void func(int idx, String str, List<List<String>> res, List<String> list)
    {
        if(idx == str.length())
        {
            res.add(new ArrayList<>(list));
            return;
        }
        for(int i = idx; i < str.length(); i++)
        {
            String sub = str.substring(idx, i + 1);
            if(rev(sub))
            {
                list.add(sub);
                func(i + 1, str, res, list);
                list.remove(list.size() - 1);
            }
        }
    }

    public static boolean rev(String s)
    {
        return s.equals(new StringBuilder(s).reverse().toString());
    }
}