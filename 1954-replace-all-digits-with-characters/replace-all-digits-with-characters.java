class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        for(int i = 0; i < s.length(); i += 2)
        {
            char ch1 = s.charAt(i);
            if(i + 1 >= s.length())
                break;
            int val = Character.getNumericValue(s.charAt(i + 1));
            char ch2 = (char)(ch1 + val);
            sb.setCharAt(i + 1, ch2);
        }
        return sb.toString();
    }
}