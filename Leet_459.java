public class Solution {
    public boolean repeatedSubstringPattern(String s) {
        String t = s + s;
        String x = t.substring(1 , t.length() - 1);

        if(x.contains(s)) {
            return true;
        }
        return false;
    }
} {
    
}
