class Solution {
    public String reverseOnlyLetters(String s) {
        int start = 0;
        int end = s.length() - 1;
        char[] arr = s.toCharArray();
        while (start < end) {
            if (!Character.isLetter(arr[start])) {
                start ++;
            }
            else if (!Character.isLetter(arr[end])) {
                end --;
            }
            else {
                char temp = arr[end];
                arr[end] = arr[start];
                arr[start] = temp;
                start++;
                end--;
            }
        }
        return new String(arr);
    }
}