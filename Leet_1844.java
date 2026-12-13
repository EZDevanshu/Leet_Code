class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i = 0 ; i < s.length() ; i++) {
            if(!Character.isDigit(s.charAt(i))){
                sb.append(s.charAt(i));
            }
            else {
                int as = (int)s.charAt(i - 1) + (s.charAt(i) - '0');
                sb.append((char)as);
            }
        }

        return sb.toString();
    }
}