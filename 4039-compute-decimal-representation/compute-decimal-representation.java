class Solution {
    public int[] decimalRepresentation(int n) {
        String str = String.valueOf(n);
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0; i < str.length(); i++)
        {
            StringBuilder sb = new StringBuilder();
            char ch = str.charAt(i);
            if(ch == '0')
                continue;
            sb.append(ch);
            for(int j = i + 1; j < str.length(); j++)
            {
                sb.append("0");
            }
            list.add(Integer.parseInt(sb.toString()));
        }
        int arr[] = new int[list.size()];
        for(int i = 0; i < list.size(); i++)
        {
            arr[i] = list.get(i);
        }
        return arr;
    }
}