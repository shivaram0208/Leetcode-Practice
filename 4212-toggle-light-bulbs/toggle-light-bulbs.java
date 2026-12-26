class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean check[] = new boolean[101];
        List<Integer> list = new ArrayList<>();
        for(int val : bulbs)
        {
            if(!check[val])
            {
                check[val] = true;
                list.add(val);
            }
            else
            {
                check[val] = false;
                list.remove(Integer.valueOf(val));
            }
        }
        Collections.sort(list);
        return list;
    }
}