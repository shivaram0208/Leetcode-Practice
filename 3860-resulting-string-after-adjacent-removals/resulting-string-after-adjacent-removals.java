class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s);
        int i = 0;
        while(i < sb.length() - 1 && sb.length() >= 2)
        {
            char ch1 = sb.charAt(i), ch2 = sb.charAt(i + 1);
            int val = Math.abs((ch1 - 'a') - (ch2 - 'a'));
            if(val == 1 || val == 25)
            {
                sb.deleteCharAt(i);
                sb.deleteCharAt(i);
                if(i > 0)
                    i--;
            }
            else
                i++;
        }
        return sb.toString();
    }
}